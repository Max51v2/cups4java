package org.cups4j.operations;

import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.cups4j.CupsAuthentication;
import org.cups4j.CupsPrinter;
import org.cups4j.http.IppClient;
import org.cups4j.http.IppRequest;
import org.cups4j.http.JdkIppRequest;
import org.cups4j.http.RetryingIppClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class IppHttp {

	//Force usage Through getInstance
	private IppHttp(){}

	//Singleton
    private static IppHttp instance;
    public static synchronized IppHttp getInstance() {
        
        //Création d'un objet si l'instance n'existe pas
        if (instance == null) {
            
            //Création instance
            instance = new IppHttp();
            
            //Log
            String date = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
            System.out.println(date+" : IppHttp.java => Info : new instance created");
        }
        return instance;
    }


	//VAR
	private final Logger log = LoggerFactory.getLogger(IppHttp.class);
	private int CUPSTIMEOUT = Integer.parseInt(System.getProperty("cups4j.timeout", "10000"));

	private RetryingIppClient getClient(){
		return new 
			RetryingIppClient(HttpClient.newBuilder()
			.followRedirects(HttpClient.Redirect.NEVER)
			.connectTimeout(Duration.ofMillis(CUPSTIMEOUT))
			.build());
	}

	/**
	 * Sets the HTTP request timeout
	 * <p>
	 * This shouldn't be used to dynamically change timeout as it's a singleton.
	 * => This would mean improper timeout could be applied if you're using cups4j in async classes !
	 * </p>
	 *
	 * @param timeoutMS      timeout in milliseconds
	 * 
	 * @since 0.9.0
	 */
	public void setTimeout(String timeoutMS){
		CUPSTIMEOUT = Integer.parseInt(System.getProperty("cups4j.timeout", timeoutMS));
	}

	public IppClient createHttpClient() {
		return getClient();
	}

	public IppRequest createRequest(URI uri) {
		return JdkIppRequest.post(uri);
	}

	public void setHttpHeaders(
			IppRequest httpPost,
			CupsPrinter targetPrinter,
			CupsAuthentication creds) {
		setHttpHeaders(httpPost, targetPrinter, creds, null);
	}

	/**
	 * Sets the HTTP headers for an IPP request.
	 * <p>
	 * Basic authentication is only sent over {@code https}. Over plain
	 * {@code http} it is rejected unless the system property
	 * {@code cups4j.allowInsecureAuth} is set to {@code true}. A {@code null}
	 * URI keeps the legacy behaviour and skips this check.
	 * </p>
	 *
	 * @param httpPost      HTTP request
	 * @param targetPrinter target printer, may be {@code null}
	 * @param creds         credentials, may be {@code null}
	 * @param uri           request URI, may be {@code null} for the legacy API
	 * @throws IllegalStateException    if credentials would be sent over HTTP
	 *                                  without opt-in
	 * @throws IllegalArgumentException if the URI uses a non-HTTP(S) scheme
	 * @since 0.8.4
	 */
	public void setHttpHeaders(
			IppRequest httpPost,
			CupsPrinter targetPrinter,
			CupsAuthentication creds,
			URI uri) {
		String group = (targetPrinter == null) ? "local" : targetPrinter.getName();
		group = group.replaceAll("[\\r\\n]", "");
		httpPost.addHeader("target-group", group);
		log.debug("HTTP header 'target-group' is set to '{}'", group);

		if (hasCredentials(creds)) {
			checkAuthAllowed(uri);
			String auth = creds.getUserid() + ":" + creds.getPassword();
			byte[] encodedAuth =
					Base64.encodeBase64(auth.getBytes(StandardCharsets.ISO_8859_1));
			String authHeader = "Basic " + new String(encodedAuth);
			httpPost.setHeader("Authorization", authHeader);
		}
	}

	private boolean hasCredentials(CupsAuthentication creds) {
		return creds != null && StringUtils.isNotBlank(creds.getUserid())
				&& StringUtils.isNotBlank(creds.getPassword());
	}

	private void checkAuthAllowed(URI uri) {
		if (uri == null) {
			return;
		}
		String scheme = uri.getScheme();
		if ("https".equalsIgnoreCase(scheme) || "ipps".equalsIgnoreCase(scheme)) {
			return;
		}
		if ("http".equalsIgnoreCase(scheme) || "ipp".equalsIgnoreCase(scheme)) {
			if (!Boolean.parseBoolean(System.getProperty("cups4j.allowInsecureAuth", "false"))) {
				throw new IllegalStateException("Basic authentication over insecure HTTP is disabled for "
						+ uri + "; use HTTPS or set -Dcups4j.allowInsecureAuth=true");
			}
			return;
		}
		throw new IllegalArgumentException(
				"Unsupported scheme for Basic authentication: " + scheme);
	}

}
