package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* loaded from: classes.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private String f33739b;

    /* renamed from: a, reason: collision with root package name */
    private int f33738a = 4;

    /* renamed from: c, reason: collision with root package name */
    private d f33740c = new c();

    public void a(Context context, int i10, String str) {
        this.f33738a = i10;
        this.f33739b = str;
        this.f33740c.a(context, "HMSCore");
    }

    public void b(int i10, String str, String str2, Throwable th2) {
        try {
            if (a(i10)) {
                e a2 = a(i10, str, str2, th2);
                String str3 = a2.c() + a2.a();
                this.f33740c.a(str3, i10, str, str2 + '\n' + Log.getStackTraceString(th2));
            }
        } catch (OutOfMemoryError unused) {
            b();
        }
    }

    public d a() {
        return this.f33740c;
    }

    public void a(d dVar) {
        this.f33740c = dVar;
    }

    private void b() {
        try {
            Log.e("HMSSDK_LogAdaptor", "log happened OOM error.");
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i10) {
        return i10 >= this.f33738a;
    }

    public void a(int i10, String str, String str2) {
        try {
            if (a(i10)) {
                e a2 = a(i10, str, str2, null);
                this.f33740c.a(a2.c() + a2.a(), i10, str, str2);
            }
        } catch (OutOfMemoryError unused) {
            b();
        }
    }

    public void a(String str, String str2) {
        try {
            e a2 = a(4, str, str2, null);
            this.f33740c.a(a2.c() + '\n' + a2.a(), 4, str, str2);
        } catch (OutOfMemoryError unused) {
            b();
        }
    }

    private e a(int i10, String str, String str2, Throwable th2) {
        e eVar = new e(8, this.f33739b, i10, str);
        eVar.a((e) str2);
        eVar.a(th2);
        return eVar;
    }
}
