package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.api.entity.auth.Scope;
import java.util.List;

/* loaded from: classes4.dex */
public class ConnectInfo implements IMessageEntity {

    /* renamed from: a, reason: collision with root package name */
    @Packed
    private List<String> f34972a;

    /* renamed from: b, reason: collision with root package name */
    @Packed
    private List<Scope> f34973b;

    /* renamed from: c, reason: collision with root package name */
    @Packed
    private String f34974c;

    /* renamed from: d, reason: collision with root package name */
    @Packed
    private String f34975d;

    public ConnectInfo() {
    }

    public List<String> getApiNameList() {
        return this.f34972a;
    }

    public String getFingerprint() {
        return this.f34974c;
    }

    public List<Scope> getScopeList() {
        return this.f34973b;
    }

    public String getSubAppID() {
        return this.f34975d;
    }

    public void setApiNameList(List<String> list) {
        this.f34972a = list;
    }

    public void setFingerprint(String str) {
        this.f34974c = str;
    }

    public void setScopeList(List<Scope> list) {
        this.f34973b = list;
    }

    public void setSubAppID(String str) {
        this.f34975d = str;
    }

    public ConnectInfo(List<String> list, List<Scope> list2, String str, String str2) {
        this.f34972a = list;
        this.f34973b = list2;
        this.f34974c = str;
        this.f34975d = str2;
    }
}
