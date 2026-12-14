package com.pichillilorenzo.flutter_inappwebview_android.types;

import A.AbstractC0032a;
import Rh.C;
import io.sentry.protocol.User;
import java.util.Arrays;
import java.util.Map;
import mi.AbstractC4307q;

/* loaded from: classes4.dex */
public class CustomTabsActionButton {
    private String description;
    private byte[] icon;

    /* renamed from: id, reason: collision with root package name */
    private int f40019id;
    private boolean shouldTint;

    public CustomTabsActionButton(int i10, byte[] bArr, String str, boolean z5) {
        this.f40019id = i10;
        this.icon = bArr;
        this.description = str;
        this.shouldTint = z5;
    }

    public static CustomTabsActionButton fromMap(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        return new CustomTabsActionButton(((Integer) map.get(User.JsonKeys.ID)).intValue(), (byte[]) map.get("icon"), (String) map.get("description"), ((Boolean) map.get("shouldTint")).booleanValue());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CustomTabsActionButton customTabsActionButton = (CustomTabsActionButton) obj;
        if (this.f40019id == customTabsActionButton.f40019id && this.shouldTint == customTabsActionButton.shouldTint && Arrays.equals(this.icon, customTabsActionButton.icon)) {
            return this.description.equals(customTabsActionButton.description);
        }
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public byte[] getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f40019id;
    }

    public int hashCode() {
        return C.e(AbstractC4307q.d(this.f40019id * 31, 31, this.icon), 31, this.description) + (this.shouldTint ? 1 : 0);
    }

    public boolean isShouldTint() {
        return this.shouldTint;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setIcon(byte[] bArr) {
        this.icon = bArr;
    }

    public void setId(int i10) {
        this.f40019id = i10;
    }

    public void setShouldTint(boolean z5) {
        this.shouldTint = z5;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CustomTabsActionButton{id=");
        sb2.append(this.f40019id);
        sb2.append(", icon=");
        sb2.append(Arrays.toString(this.icon));
        sb2.append(", description='");
        sb2.append(this.description);
        sb2.append("', shouldTint=");
        return AbstractC0032a.h(sb2, this.shouldTint, '}');
    }
}
