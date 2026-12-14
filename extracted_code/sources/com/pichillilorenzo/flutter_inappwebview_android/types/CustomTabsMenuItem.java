package com.pichillilorenzo.flutter_inappwebview_android.types;

import A.B;
import io.sentry.protocol.User;
import java.util.Map;

/* loaded from: classes4.dex */
public class CustomTabsMenuItem {

    /* renamed from: id, reason: collision with root package name */
    private int f40020id;
    private String label;

    public CustomTabsMenuItem(int i10, String str) {
        this.f40020id = i10;
        this.label = str;
    }

    public static CustomTabsMenuItem fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new CustomTabsMenuItem(((Integer) map.get(User.JsonKeys.ID)).intValue(), (String) map.get("label"));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CustomTabsMenuItem customTabsMenuItem = (CustomTabsMenuItem) obj;
        if (this.f40020id != customTabsMenuItem.f40020id) {
            return false;
        }
        return this.label.equals(customTabsMenuItem.label);
    }

    public int getId() {
        return this.f40020id;
    }

    public String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return this.label.hashCode() + (this.f40020id * 31);
    }

    public void setId(int i10) {
        this.f40020id = i10;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CustomTabsMenuItem{id=");
        sb2.append(this.f40020id);
        sb2.append(", label='");
        return B.q(sb2, this.label, "'}");
    }
}
