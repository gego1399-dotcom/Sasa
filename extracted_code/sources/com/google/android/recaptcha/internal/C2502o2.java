package com.google.android.recaptcha.internal;

import A0.C0065i;
import java.util.ArrayDeque;
import java.util.Optional;

/* renamed from: com.google.android.recaptcha.internal.o2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2502o2 {

    /* renamed from: a, reason: collision with root package name */
    public final Ig.J f32561a;

    /* renamed from: b, reason: collision with root package name */
    public final C2446i0 f32562b = new C2446i0(5);

    /* renamed from: c, reason: collision with root package name */
    public final C0065i f32563c;

    public C2502o2(Ig.J j10, C0065i c0065i) {
        this.f32561a = j10;
        this.f32563c = c0065i;
    }

    public final Optional a() {
        E2 e22;
        try {
            ArrayDeque arrayDeque = (ArrayDeque) this.f32562b.f32377a;
            if (arrayDeque.isEmpty()) {
                throw new W();
            }
            C2543t c2543t = (C2543t) arrayDeque.pop();
            long j10 = c2543t.f32646a;
            long j11 = c2543t.f32647b;
            long j12 = c2543t.f32648c;
            Ig.J j13 = this.f32561a;
            if (j13.f7986b < j11) {
                return Optional.of(E2.f31603H);
            }
            this.f32563c.q(j10);
            if (j12 == 0) {
                while (j13.f7986b > j11) {
                    j13.l();
                }
            }
            return Optional.empty();
        } catch (W unused) {
            e22 = E2.f31627x;
            return Optional.of(e22);
        } catch (Y7 e10) {
            e = e10;
            throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e);
        } catch (k8 e11) {
            e = e11;
            throw new AssertionError(A6.a("CEiv6BFfPnitUE+D"), e);
        } catch (C2598z0 unused2) {
            e22 = E2.f31603H;
            return Optional.of(e22);
        }
    }
}
