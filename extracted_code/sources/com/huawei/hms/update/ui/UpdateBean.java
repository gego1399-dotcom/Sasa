package com.huawei.hms.update.ui;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class UpdateBean implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f35039a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f35040b;

    /* renamed from: c, reason: collision with root package name */
    private String f35041c;

    /* renamed from: d, reason: collision with root package name */
    private int f35042d;

    /* renamed from: e, reason: collision with root package name */
    private String f35043e;

    /* renamed from: f, reason: collision with root package name */
    private String f35044f;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f35045g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f35046h = true;

    private static <T> T a(T t9) {
        return t9;
    }

    public String getClientAppId() {
        return (String) a(this.f35043e);
    }

    public String getClientAppName() {
        return (String) a(this.f35044f);
    }

    public String getClientPackageName() {
        return (String) a(this.f35041c);
    }

    public int getClientVersionCode() {
        return ((Integer) a(Integer.valueOf(this.f35042d))).intValue();
    }

    public boolean getResolutionInstallHMS() {
        return this.f35040b;
    }

    public ArrayList getTypeList() {
        return (ArrayList) a(this.f35045g);
    }

    public boolean isHmsOrApkUpgrade() {
        return ((Boolean) a(Boolean.valueOf(this.f35039a))).booleanValue();
    }

    public boolean isNeedConfirm() {
        return ((Boolean) a(Boolean.valueOf(this.f35046h))).booleanValue();
    }

    public void setClientAppId(String str) {
        this.f35043e = str;
    }

    public void setClientAppName(String str) {
        this.f35044f = str;
    }

    public void setClientPackageName(String str) {
        this.f35041c = str;
    }

    public void setClientVersionCode(int i10) {
        this.f35042d = i10;
    }

    public void setHmsOrApkUpgrade(boolean z5) {
        this.f35039a = z5;
    }

    public void setNeedConfirm(boolean z5) {
        this.f35046h = z5;
    }

    public void setResolutionInstallHMS(boolean z5) {
        this.f35040b = z5;
    }

    public void setTypeList(ArrayList arrayList) {
        this.f35045g = arrayList;
    }
}
