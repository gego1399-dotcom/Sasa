package com.pichillilorenzo.flutter_inappwebview_android.types;

import A.B;
import C4.d;
import C4.p;
import D4.A;
import D4.H;
import D4.v;
import android.webkit.WebResourceError;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class WebResourceErrorExt {
    private String description;
    private int type;

    public WebResourceErrorExt(int i10, String str) {
        this.type = i10;
        this.description = str;
    }

    public static WebResourceErrorExt fromWebResourceError(WebResourceError webResourceError) {
        return new WebResourceErrorExt(webResourceError.getErrorCode(), webResourceError.getDescription().toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WebResourceErrorExt webResourceErrorExt = (WebResourceErrorExt) obj;
        if (this.type != webResourceErrorExt.type) {
            return false;
        }
        return this.description.equals(webResourceErrorExt.description);
    }

    public String getDescription() {
        return this.description;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return this.description.hashCode() + (this.type * 31);
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public Map<String, Object> toMap() {
        HashMap hashMap = new HashMap();
        hashMap.put("type", Integer.valueOf(getType()));
        hashMap.put("description", getDescription());
        return hashMap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("WebResourceErrorExt{type=");
        sb2.append(this.type);
        sb2.append(", description='");
        return B.q(sb2, this.description, "'}");
    }

    public static WebResourceErrorExt fromWebResourceError(p pVar) {
        int i10;
        String str;
        if (d.b("WEB_RESOURCE_ERROR_GET_CODE")) {
            v vVar = (v) pVar;
            if (vVar.f3333a == null) {
                H h6 = A.f3291a;
                vVar.f3333a = (WebResourceError) h6.f3301a.convertWebResourceError(Proxy.getInvocationHandler(vVar.f3334b));
            }
            i10 = vVar.f3333a.getErrorCode();
        } else {
            i10 = -1;
        }
        if (d.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION")) {
            v vVar2 = (v) pVar;
            if (vVar2.f3333a == null) {
                H h10 = A.f3291a;
                vVar2.f3333a = (WebResourceError) h10.f3301a.convertWebResourceError(Proxy.getInvocationHandler(vVar2.f3334b));
            }
            str = vVar2.f3333a.getDescription().toString();
        } else {
            str = "";
        }
        return new WebResourceErrorExt(i10, str);
    }
}
