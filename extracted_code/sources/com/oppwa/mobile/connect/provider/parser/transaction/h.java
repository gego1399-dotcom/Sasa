package com.oppwa.mobile.connect.provider.parser.transaction;

import com.huawei.hms.framework.common.ContainerUtils;
import com.oppwa.mobile.connect.provider.model.response.transaction.DefaultTransactionResponse;
import com.oppwa.mobile.connect.provider.model.response.transaction.Redirect;
import com.oppwa.mobile.connect.utils.Logger;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Optional;
import java.util.StringJoiner;

/* loaded from: classes4.dex */
class h extends f {
    @Override // com.oppwa.mobile.connect.provider.parser.transaction.f
    public String a(DefaultTransactionResponse defaultTransactionResponse) {
        return (String) Optional.ofNullable(defaultTransactionResponse.getRedirect()).map(new l(this, 3)).orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Redirect redirect) {
        List<Redirect.Parameter> parameters;
        String url = redirect.getUrl();
        if (url == null || (parameters = redirect.getParameters()) == null) {
            return url;
        }
        StringJoiner stringJoiner = new StringJoiner(ContainerUtils.FIELD_DELIMITER);
        for (Redirect.Parameter parameter : parameters) {
            try {
                stringJoiner.add(parameter.getName() + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(parameter.getValue(), kotlin.text.a.f50919a.name()));
            } catch (UnsupportedEncodingException e10) {
                Logger.error(e10);
                throw new IllegalStateException("Fail to encode url parameter", e10);
            }
        }
        return url + "?" + stringJoiner;
    }
}
