package com.heytap.log.nx.http;

public interface INxHttpClient {

    default com.heytap.log.nx.http.NxResponse sendRequest(com.heytap.log.nx.http.NxRequest arg0) { return null; }

    default com.heytap.log.nx.http.NxResponse downloadRequest(com.heytap.log.nx.http.NxRequest arg0) { return null; }
}
