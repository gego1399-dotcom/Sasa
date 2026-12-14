package com.google.android.recaptcha.internal;

import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedSet;

/* renamed from: com.google.android.recaptcha.internal.n2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2493n2 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f32538a;

    static {
        C2523q5 c2523q5;
        AbstractC2505o5 abstractC2505o5;
        C2446i0 c2446i0 = new C2446i0(19);
        c2446i0.n(new Long[]{-80L, -74L}, G7.f31723a);
        c2446i0.n(new Long[]{-58L, -73L}, G7.f31725b);
        c2446i0.n(new Long[]{-44L, -41L}, G7.f31727c);
        c2446i0.n(new Long[]{-51L, -20L}, G7.f31729d);
        c2446i0.n(new Long[]{-82L, -15L}, G7.f31730e);
        c2446i0.n(new Long[]{-69L, -17L}, G7.f31731f);
        c2446i0.n(new Long[]{-59L, -64L}, G7.f31732g);
        c2446i0.n(new Long[]{-49L, -46L}, G7.f31733h);
        c2446i0.n(new Long[]{-55L, -5L}, G7.f31734i);
        c2446i0.n(new Long[]{-7L, -84L}, G7.f31735j);
        c2446i0.n(new Long[]{-70L, -34L}, G7.f31736k);
        c2446i0.n(new Long[]{-83L, -18L}, G7.f31737l);
        c2446i0.n(new Long[]{-32L, -13L}, G7.m);
        c2446i0.n(new Long[]{-85L, -47L}, G7.n);
        c2446i0.n(new Long[]{-86L, -16L}, G7.f31738o);
        c2446i0.n(new Long[]{-89L, -48L}, G7.f31739p);
        c2446i0.n(new Long[]{-30L, -14L}, G7.f31740q);
        c2446i0.n(new Long[]{-60L, -75L}, G7.f31741r);
        c2446i0.n(new Long[]{-45L, -79L}, G7.f31742s);
        c2446i0.n(new Long[]{-65L, -66L}, G7.f31743t);
        c2446i0.n(new Long[]{-19L, -72L}, G7.u);
        c2446i0.n(new Long[]{-62L, -39L}, G7.f31745w);
        c2446i0.n(new Long[]{-23L, -42L}, G7.f31746x);
        c2446i0.n(new Long[]{-25L}, G7.f31747y);
        c2446i0.n(new Long[]{-3L}, G7.f31748z);
        c2446i0.n(new Long[]{-10L}, G7.f31687A);
        c2446i0.n(new Long[]{-67L}, G7.f31688B);
        c2446i0.n(new Long[]{-28L}, G7.f31689C);
        c2446i0.n(new Long[]{-12L}, G7.f31691E);
        c2446i0.n(new Long[]{-27L}, G7.f31693G);
        c2446i0.n(new Long[]{-71L}, G7.f31694H);
        c2446i0.n(new Long[]{-37L}, G7.f31695I);
        c2446i0.n(new Long[]{-8L}, G7.f31696J);
        c2446i0.n(new Long[]{-1L}, G7.f31697K);
        c2446i0.n(new Long[]{-38L}, G7.f31698L);
        c2446i0.n(new Long[]{-52L}, G7.f31699M);
        c2446i0.n(new Long[]{-35L}, G7.f31700N);
        c2446i0.n(new Long[]{-78L}, G7.f31701O);
        c2446i0.n(new Long[]{-77L}, G7.f31703P);
        c2446i0.n(new Long[]{-87L}, G7.f31705Q);
        c2446i0.n(new Long[]{-4L}, G7.f31707R);
        c2446i0.n(new Long[]{-61L}, G7.f31709S);
        c2446i0.n(new Long[]{-50L}, G7.f31711T);
        c2446i0.n(new Long[]{-2L}, G7.f31714V);
        c2446i0.n(new Long[]{-76L}, G7.f31692F);
        c2446i0.n(new Long[]{-24L}, G7.f31690D);
        c2446i0.n(new Long[]{-63L}, G7.f31715W);
        c2446i0.n(new Long[]{-68L}, G7.f31717X);
        c2446i0.n(new Long[]{-81L}, G7.f31719Y);
        c2446i0.n(new Long[]{-11L}, G7.f31744v);
        c2446i0.n(new Long[]{-26L}, G7.f31721Z);
        c2446i0.n(new Long[]{-53L}, G7.f31702O0);
        c2446i0.n(new Long[]{-31L}, G7.f31704P0);
        c2446i0.n(new Long[]{-56L}, G7.f31713U0);
        c2446i0.n(new Long[]{-57L}, G7.V0);
        c2446i0.n(new Long[]{-29L}, G7.f31706Q0);
        c2446i0.n(new Long[]{-36L}, G7.f31708R0);
        c2446i0.n(new Long[]{-21L}, G7.f31710S0);
        c2446i0.n(new Long[]{-22L}, G7.f31712T0);
        c2446i0.n(new Long[]{-40L}, G7.f31716W0);
        c2446i0.n(new Long[]{-54L}, G7.f31718X0);
        c2446i0.n(new Long[]{-6L}, G7.f31720Y0);
        c2446i0.n(new Long[]{-33L}, G7.f31722Z0);
        c2446i0.n(new Long[]{-88L}, G7.f31724a1);
        c2446i0.n(new Long[]{-9L}, G7.f31726b1);
        c2446i0.n(new Long[]{-43L}, G7.f31728c1);
        C2415e5 c2415e5 = (C2415e5) c2446i0.f32377a;
        if (c2415e5 == null) {
            c2523q5 = C2424f5.f32316d;
        } else {
            Collection entrySet = c2415e5.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                c2523q5 = C2424f5.f32316d;
            } else {
                C2379a5 c2379a5 = (C2379a5) entrySet;
                E6.m mVar = new E6.m(c2379a5.f32173b.size());
                Iterator it = c2379a5.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    C2496n5 c2496n5 = (C2496n5) entry.getValue();
                    int i11 = c2496n5.f32546b;
                    if (i11 == 0) {
                        abstractC2505o5 = C2603z5.f32851j;
                    } else if (i11 != 1) {
                        if (c2496n5.f32548d == null || AbstractC2505o5.x(i11) != c2496n5.f32548d.length) {
                            abstractC2505o5 = AbstractC2505o5.A(c2496n5.f32546b, c2496n5.f32545a);
                            c2496n5.f32546b = abstractC2505o5.size();
                        } else {
                            int i12 = c2496n5.f32546b;
                            Object[] objArr = c2496n5.f32545a;
                            int length = objArr.length;
                            if (i12 < (length >> 1) + (length >> 2)) {
                                objArr = Arrays.copyOf(objArr, i12);
                            }
                            abstractC2505o5 = new C2603z5(c2496n5.f32549e, r12.length - 1, c2496n5.f32546b, objArr, c2496n5.f32548d);
                        }
                        c2496n5.f32547c = true;
                        c2496n5.f32548d = null;
                    } else {
                        Object obj = c2496n5.f32545a[0];
                        Objects.requireNonNull(obj);
                        abstractC2505o5 = new C2514p5(1, obj);
                    }
                    int i13 = AbstractC2505o5.f32571c;
                    if (abstractC2505o5 == null || (abstractC2505o5 instanceof SortedSet) || abstractC2505o5.t()) {
                        Object[] array = abstractC2505o5.toArray(AbstractC2433g5.f32343a);
                        abstractC2505o5 = AbstractC2505o5.A(array.length, array);
                    }
                    if (!abstractC2505o5.isEmpty()) {
                        mVar.p(key, abstractC2505o5);
                        i10 += abstractC2505o5.size();
                    }
                }
                c2523q5 = new C2523q5(mVar.q(), i10);
            }
        }
        C2514p5 c2514p5 = c2523q5.f32604c;
        if (c2514p5 == null) {
            c2514p5 = new C2514p5(0, c2523q5);
            c2523q5.f32604c = c2514p5;
        }
        AbstractC2597z f6 = c2514p5.f();
        while (f6.hasNext()) {
            Map.Entry entry2 = (Map.Entry) f6.next();
            if (((Long) entry2.getValue()).longValue() > -1 || ((Long) entry2.getValue()).longValue() < -89) {
                throw new C2385b2(A6.a("DkWkogARIjm8VAqEzyEdNWdUqAjIW8EtmA==").concat(String.valueOf(entry2.getValue())));
            }
        }
        HashMap hashMap = new HashMap();
        C2514p5 c2514p52 = c2523q5.f32604c;
        if (c2514p52 == null) {
            c2514p52 = new C2514p5(0, c2523q5);
            c2523q5.f32604c = c2514p52;
        }
        AbstractC2597z f10 = c2514p52.f();
        while (f10.hasNext()) {
            Map.Entry entry3 = (Map.Entry) f10.next();
            G7 g72 = (G7) entry3.getKey();
            Long l10 = (Long) entry3.getValue();
            long longValue = l10.longValue();
            if (hashMap.containsKey(l10)) {
                String valueOf = String.valueOf(hashMap.get(l10));
                String valueOf2 = String.valueOf(g72);
                StringBuilder sb2 = new StringBuilder(valueOf.length() + String.valueOf(longValue).length() + 27 + 5 + valueOf2.length());
                sb2.append(A6.a("H16u7wATM3S4Tl6egTYIeX5f+xfdXtsmmA=="));
                sb2.append(longValue);
                sb2.append(A6.a("cQk="));
                sb2.append(valueOf);
                sb2.append(A6.a("a0ivq0U="));
                sb2.append(valueOf2);
                throw new C2385b2(sb2.toString());
            }
            hashMap.put(l10, g72);
        }
        f32538a = hashMap;
    }
}
