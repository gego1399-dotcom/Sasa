package androidx.compose.ui.draw;

import A.AbstractC0032a;
import A.B;
import A0.C0070n;
import Q0.C0704j;
import Q0.U;
import S0.AbstractC0863d0;
import S0.AbstractC0882q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import t0.InterfaceC4824e;
import z0.C5367e;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "LS0/d0;", "Landroidx/compose/ui/draw/PainterNode;", "LF0/a;", "painter", "LF0/a;", "getPainter", "()LF0/a;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* data */ class PainterElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4824e f20873a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20874b;

    /* renamed from: c, reason: collision with root package name */
    public final C0070n f20875c;
    private final F0.a painter;

    public PainterElement(F0.a aVar, InterfaceC4824e interfaceC4824e, float f6, C0070n c0070n) {
        this.painter = aVar;
        this.f20873a = interfaceC4824e;
        this.f20874b = f6;
        this.f20875c = c0070n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        if (!Intrinsics.areEqual(this.painter, painterElement.painter) || !Intrinsics.areEqual(this.f20873a, painterElement.f20873a)) {
            return false;
        }
        U u = C0704j.f12627a;
        return Intrinsics.areEqual(u, u) && Float.compare(this.f20874b, painterElement.f20874b) == 0 && Intrinsics.areEqual(this.f20875c, painterElement.f20875c);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new PainterNode(this.painter, this.f20873a, this.f20874b, this.f20875c);
    }

    public final int hashCode() {
        int c2 = AbstractC0032a.c(this.f20874b, (C0704j.f12627a.hashCode() + ((this.f20873a.hashCode() + B.h(this.painter.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        C0070n c0070n = this.f20875c;
        return c2 + (c0070n == null ? 0 : c0070n.hashCode());
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        PainterNode painterNode = (PainterNode) abstractC4836q;
        painterNode.getClass();
        boolean a2 = C5367e.a(painterNode.getPainter().d(), this.painter.d());
        painterNode.P0(this.painter);
        painterNode.f20876o = this.f20873a;
        painterNode.f20877p = this.f20874b;
        painterNode.f20878q = this.f20875c;
        if (!a2) {
            AbstractC0882q.j(painterNode);
        }
        AbstractC0882q.i(painterNode);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.painter + ", sizeToIntrinsics=true, alignment=" + this.f20873a + ", contentScale=" + C0704j.f12627a + ", alpha=" + this.f20874b + ", colorFilter=" + this.f20875c + ')';
    }
}
