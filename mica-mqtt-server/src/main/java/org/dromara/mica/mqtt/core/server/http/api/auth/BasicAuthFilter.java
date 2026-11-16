/*
 * Copyright (c) 2019-2029, Dreamlu 卢春梦 (596392912@qq.com & dreamlu.net).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.dromara.mica.mqtt.core.server.http.api.auth;

/**
 * Basic 认证,内部委托给 {@link TokenAuthFilter} + {@link BasicAuthValidator}。
 *
 * @author L.cm
 */
public class BasicAuthFilter extends TokenAuthFilter {
	public static final String SCHEME = "Basic";

	public BasicAuthFilter(String username, String password) {
		super(TokenAuthFilter.AUTHORIZATION_HEADER_NAME, SCHEME, new BasicAuthValidator(username, password));
	}
}

// f0a27e
