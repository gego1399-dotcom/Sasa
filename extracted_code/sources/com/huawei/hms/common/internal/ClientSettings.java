package com.huawei.hms.common.internal;

import android.app.Activity;
import com.huawei.hms.support.api.client.SubAppInfo;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes4.dex */
public class ClientSettings {

    /* renamed from: a, reason: collision with root package name */
    private String f33825a;

    /* renamed from: b, reason: collision with root package name */
    private String f33826b;

    /* renamed from: c, reason: collision with root package name */
    private List<Scope> f33827c;

    /* renamed from: d, reason: collision with root package name */
    private String f33828d;

    /* renamed from: e, reason: collision with root package name */
    private List<String> f33829e;

    /* renamed from: f, reason: collision with root package name */
    private String f33830f;

    /* renamed from: g, reason: collision with root package name */
    private SubAppInfo f33831g;

    /* renamed from: h, reason: collision with root package name */
    private WeakReference<Activity> f33832h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f33833i;

    /* renamed from: j, reason: collision with root package name */
    private String f33834j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f33835k;

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2) {
        this.f33825a = str;
        this.f33826b = str2;
        this.f33827c = list;
        this.f33828d = str3;
        this.f33829e = list2;
    }

    public List<String> getApiName() {
        return this.f33829e;
    }

    public String getAppID() {
        return this.f33828d;
    }

    public String getClientClassName() {
        return this.f33826b;
    }

    public String getClientPackageName() {
        return this.f33825a;
    }

    public Activity getCpActivity() {
        WeakReference<Activity> weakReference = this.f33832h;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public String getCpID() {
        return this.f33830f;
    }

    public String getInnerHmsPkg() {
        return this.f33834j;
    }

    public List<Scope> getScopes() {
        return this.f33827c;
    }

    public SubAppInfo getSubAppID() {
        return this.f33831g;
    }

    public boolean isHasActivity() {
        return this.f33833i;
    }

    public boolean isUseInnerHms() {
        return this.f33835k;
    }

    public void setApiName(List<String> list) {
        this.f33829e = list;
    }

    public void setAppID(String str) {
        this.f33828d = str;
    }

    public void setClientClassName(String str) {
        this.f33826b = str;
    }

    public void setClientPackageName(String str) {
        this.f33825a = str;
    }

    public void setCpActivity(Activity activity) {
        this.f33832h = new WeakReference<>(activity);
        this.f33833i = true;
    }

    public void setCpID(String str) {
        this.f33830f = str;
    }

    public void setInnerHmsPkg(String str) {
        this.f33834j = str;
    }

    public void setScopes(List<Scope> list) {
        this.f33827c = list;
    }

    public void setSubAppId(SubAppInfo subAppInfo) {
        this.f33831g = subAppInfo;
    }

    public void setUseInnerHms(boolean z5) {
        this.f33835k = z5;
    }

    public ClientSettings(String str, String str2, List<Scope> list, String str3, List<String> list2, SubAppInfo subAppInfo) {
        this(str, str2, list, str3, list2);
        this.f33831g = subAppInfo;
    }
}
