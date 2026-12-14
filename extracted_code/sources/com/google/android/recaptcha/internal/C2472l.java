package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.recaptcha.internal.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2472l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32481a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC2490n f32482b;

    public /* synthetic */ C2472l(InterfaceC2490n interfaceC2490n, int i10) {
        this.f32481a = i10;
        this.f32482b = interfaceC2490n;
    }

    public final Object a(String str) {
        switch (this.f32481a) {
            case 0:
                String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < 2; i10++) {
                    Provider provider = Security.getProvider(strArr[i10]);
                    if (provider != null) {
                        arrayList.add(provider);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    InterfaceC2490n interfaceC2490n = this.f32482b;
                    if (!hasNext) {
                        return interfaceC2490n.e(str, null);
                    }
                    try {
                        return interfaceC2490n.e(str, (Provider) it.next());
                    } catch (Exception unused) {
                    }
                }
            case 1:
                return this.f32482b.e(str, null);
            default:
                String[] strArr2 = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
                ArrayList arrayList2 = new ArrayList();
                for (int i11 = 0; i11 < 3; i11++) {
                    Provider provider2 = Security.getProvider(strArr2[i11]);
                    if (provider2 != null) {
                        arrayList2.add(provider2);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                Exception exc = null;
                while (it2.hasNext()) {
                    try {
                        return this.f32482b.e(str, (Provider) it2.next());
                    } catch (Exception e10) {
                        if (exc == null) {
                            exc = e10;
                        }
                    }
                }
                throw new GeneralSecurityException("No good Provider found.", exc);
        }
    }
}
