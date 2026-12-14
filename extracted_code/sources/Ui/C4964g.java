package ui;

import Fi.AbstractC0379d;
import Fi.C0382g;
import dl.W;
import io.ktor.utils.io.InterfaceC3796t;
import java.io.InputStream;
import java.util.List;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;
import pl.C4602b;

/* renamed from: ui.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4964g extends Ii.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55901a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Long f55902b;

    /* renamed from: c, reason: collision with root package name */
    public final C0382g f55903c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55904d;

    public C4964g(Bi.c cVar, C0382g c0382g, Object obj) {
        this.f55904d = obj;
        Fi.q qVar = cVar.f2039c;
        List list = Fi.t.f5242a;
        String A22 = qVar.A2("Content-Length");
        this.f55902b = A22 != null ? Long.valueOf(Long.parseLong(A22)) : null;
        if (c0382g == null) {
            C0382g c0382g2 = AbstractC0379d.f5219a;
            c0382g = AbstractC0379d.f5220b;
        }
        this.f55903c = c0382g;
    }

    @Override // Ii.e
    public final Long a() {
        switch (this.f55901a) {
        }
        return this.f55902b;
    }

    @Override // Ii.e
    public final C0382g b() {
        switch (this.f55901a) {
        }
        return this.f55903c;
    }

    @Override // Ii.d
    public final InterfaceC3796t e() {
        int i10 = this.f55901a;
        Object obj = this.f55904d;
        switch (i10) {
            case 0:
                return (InterfaceC3796t) obj;
            default:
                InputStream inputStream = (InputStream) obj;
                C4061e c4061e = W.f42970a;
                ExecutorC4060d context = ExecutorC4060d.f50774b;
                Gi.e pool = Ui.a.f16234a;
                Intrinsics.d(inputStream, "<this>");
                Intrinsics.d(context, "context");
                Intrinsics.d(pool, "pool");
                return new Ti.c(new C4602b(inputStream), context);
        }
    }

    public C4964g(Pi.f fVar, C0382g c0382g, Object obj) {
        this.f55904d = obj;
        Fi.q qVar = ((Bi.c) fVar.f12471a).f2039c;
        List list = Fi.t.f5242a;
        String A22 = qVar.A2("Content-Length");
        this.f55902b = A22 != null ? Long.valueOf(Long.parseLong(A22)) : null;
        if (c0382g == null) {
            C0382g c0382g2 = AbstractC0379d.f5219a;
            c0382g = AbstractC0379d.f5220b;
        }
        this.f55903c = c0382g;
    }
}
