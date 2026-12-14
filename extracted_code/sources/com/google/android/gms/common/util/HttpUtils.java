package com.google.android.gms.common.util;

import Dc.c;
import W2.o;
import cc.l;
import cc.m;
import j$.net.URLDecoder;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class HttpUtils {
    static {
        Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
        Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
        Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");
    }

    private HttpUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap] */
    public static Map<String, String> parse(URI uri, String str) {
        String str2;
        ?? r02 = Collections.EMPTY_MAP;
        String rawQuery = uri.getRawQuery();
        if (rawQuery != null && rawQuery.length() > 0) {
            r02 = new HashMap();
            c cVar = new c(false, 8, (Object) new o(19, new l('=')));
            c cVar2 = new c(true, 8, (Object) new o(19, new l('&')));
            m mVar = new m(cVar2, rawQuery, (l) ((o) cVar2.f3498c).f17407b);
            while (mVar.hasNext()) {
                String str3 = (String) mVar.next();
                str3.getClass();
                m mVar2 = new m(cVar, str3, (l) ((o) cVar.f3498c).f17407b);
                ArrayList arrayList = new ArrayList();
                while (mVar2.hasNext()) {
                    arrayList.add((String) mVar2.next());
                }
                List unmodifiableList = Collections.unmodifiableList(arrayList);
                if (unmodifiableList.isEmpty() || unmodifiableList.size() > 2) {
                    throw new IllegalArgumentException("bad parameter");
                }
                try {
                    String decode = URLDecoder.decode((String) unmodifiableList.get(0), str == null ? "ISO-8859-1" : str);
                    if (unmodifiableList.size() == 2) {
                        try {
                            str2 = URLDecoder.decode((String) unmodifiableList.get(1), str != null ? str : "ISO-8859-1");
                        } catch (UnsupportedEncodingException e10) {
                            throw new IllegalArgumentException(e10);
                        }
                    } else {
                        str2 = null;
                    }
                    r02.put(decode, str2);
                } catch (UnsupportedEncodingException e11) {
                    throw new IllegalArgumentException(e11);
                }
            }
        }
        return r02;
    }
}
