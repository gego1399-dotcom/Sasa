package com.oppwa.mobile.connect.checkout.dialog;

import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.payment.BrandsValidation;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.model.BinInfo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2694d {

    /* renamed from: e, reason: collision with root package name */
    private static C2694d f39102e;

    /* renamed from: b, reason: collision with root package name */
    private BrandsValidation f39104b;

    /* renamed from: d, reason: collision with root package name */
    private String f39106d;

    /* renamed from: c, reason: collision with root package name */
    private Map<String, String[]> f39105c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private Set<a> f39103a = new HashSet();

    /* renamed from: com.oppwa.mobile.connect.checkout.dialog.d$a */
    public interface a {
        void onBrandsLoaded(String str, String[] strArr);
    }

    private C2694d() {
    }

    public static synchronized C2694d b() {
        C2694d c2694d;
        synchronized (C2694d.class) {
            try {
                if (f39102e == null) {
                    f39102e = new C2694d();
                }
                c2694d = f39102e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2694d;
    }

    public boolean c(String str) {
        return this.f39105c.get(str) != null;
    }

    public void a(OppPaymentProvider oppPaymentProvider, String str, String str2, BrandsValidation brandsValidation) {
        this.f39104b = brandsValidation;
        this.f39106d = str2;
        oppPaymentProvider.requestBinInfo(str, str2, new H(this));
    }

    public void b(a aVar) {
        this.f39103a.remove(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BinInfo binInfo, PaymentError paymentError) {
        if (binInfo != null) {
            String[] filterOutUnconfiguredBrands = this.f39104b.filterOutUnconfiguredBrands(binInfo.getBrands());
            b().a(this.f39106d, filterOutUnconfiguredBrands);
            b(this.f39106d, filterOutUnconfiguredBrands);
        }
    }

    private String[] b(String str) {
        return this.f39105c.get(str);
    }

    private void b(String str, String[] strArr) {
        Iterator<a> it = this.f39103a.iterator();
        while (it.hasNext()) {
            it.next().onBrandsLoaded(str, strArr);
        }
    }

    public String[] a(String str) {
        String str2 = "";
        for (String str3 : this.f39105c.keySet()) {
            if (str.startsWith(str3) && str3.length() > str2.length()) {
                str2 = str3;
            }
        }
        if (str2.length() > 0) {
            return this.f39105c.get(str2);
        }
        return null;
    }

    public void a() {
        this.f39105c = new HashMap();
        this.f39104b = null;
        this.f39106d = null;
    }

    public void a(a aVar) {
        this.f39103a.add(aVar);
    }

    private void a(String str, String[] strArr) {
        if (b(str) == null) {
            this.f39105c.put(str, strArr);
        }
    }
}
