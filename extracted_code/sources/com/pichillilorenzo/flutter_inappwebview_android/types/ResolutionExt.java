package com.pichillilorenzo.flutter_inappwebview_android.types;

import Rh.C;
import android.print.PrintAttributes;
import io.sentry.protocol.User;
import j0.f;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class ResolutionExt {
    private int horizontalDpi;

    /* renamed from: id, reason: collision with root package name */
    private String f40023id;
    private String label;
    private int verticalDpi;

    public ResolutionExt(String str, String str2, int i10, int i11) {
        this.f40023id = str;
        this.label = str2;
        this.verticalDpi = i10;
        this.horizontalDpi = i11;
    }

    public static ResolutionExt fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new ResolutionExt((String) map.get(User.JsonKeys.ID), (String) map.get("label"), ((Integer) map.get("verticalDpi")).intValue(), ((Integer) map.get("horizontalDpi")).intValue());
    }

    public static ResolutionExt fromResolution(PrintAttributes.Resolution resolution) {
        if (resolution == null) {
            return null;
        }
        return new ResolutionExt(resolution.getId(), resolution.getLabel(), resolution.getVerticalDpi(), resolution.getHorizontalDpi());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResolutionExt resolutionExt = (ResolutionExt) obj;
        if (this.verticalDpi == resolutionExt.verticalDpi && this.horizontalDpi == resolutionExt.horizontalDpi && this.f40023id.equals(resolutionExt.f40023id)) {
            return this.label.equals(resolutionExt.label);
        }
        return false;
    }

    public int getHorizontalDpi() {
        return this.horizontalDpi;
    }

    public String getId() {
        return this.f40023id;
    }

    public String getLabel() {
        return this.label;
    }

    public int getVerticalDpi() {
        return this.verticalDpi;
    }

    public int hashCode() {
        return ((C.e(this.f40023id.hashCode() * 31, 31, this.label) + this.verticalDpi) * 31) + this.horizontalDpi;
    }

    public void setHorizontalDpi(int i10) {
        this.horizontalDpi = i10;
    }

    public void setId(String str) {
        this.f40023id = str;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setVerticalDpi(int i10) {
        this.verticalDpi = i10;
    }

    public Map<String, Object> toMap() {
        HashMap hashMap = new HashMap();
        hashMap.put(User.JsonKeys.ID, this.f40023id);
        hashMap.put("label", this.label);
        hashMap.put("verticalDpi", Integer.valueOf(this.verticalDpi));
        hashMap.put("horizontalDpi", Integer.valueOf(this.horizontalDpi));
        return hashMap;
    }

    public PrintAttributes.Resolution toResolution() {
        return new PrintAttributes.Resolution(this.f40023id, this.label, this.horizontalDpi, this.verticalDpi);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ResolutionExt{id='");
        sb2.append(this.f40023id);
        sb2.append("', label='");
        sb2.append(this.label);
        sb2.append("', verticalDpi=");
        sb2.append(this.verticalDpi);
        sb2.append(", horizontalDpi=");
        return f.j(sb2, this.horizontalDpi, '}');
    }
}
