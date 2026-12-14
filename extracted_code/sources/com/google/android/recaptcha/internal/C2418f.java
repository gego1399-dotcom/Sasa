package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.recaptcha.internal.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2418f implements Y5 {

    /* renamed from: a, reason: collision with root package name */
    public final G6 f32309a;

    public C2418f(G6 g62) {
        this.f32309a = g62;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [Yd.a] */
    @Override // com.google.android.recaptcha.internal.Y5
    public final void a(byte[] bArr, byte[] bArr2) {
        List list;
        G6 g62 = this.f32309a;
        HashMap hashMap = g62.f31686a;
        List list2 = (List) hashMap.get(G6.f31685b);
        if (bArr.length >= 5) {
            int length = bArr.length;
            list = (List) hashMap.get(new C2534s(5 > length ? length : 5, bArr));
        } else {
            list = null;
        }
        if (list2 == null && list == null) {
            list2 = new ArrayList();
        } else if (list2 == null) {
            list2 = list;
        } else if (list != null) {
            list2 = new Yd.a(g62, list, list2);
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            try {
                ((C2427g) it.next()).f32334a.a(bArr, bArr2);
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("invalid signature");
    }
}
