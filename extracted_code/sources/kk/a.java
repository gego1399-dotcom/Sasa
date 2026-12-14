package Kk;

import B.O0;
import Qk.AbstractC0744z;
import ak.InterfaceC1183b;
import ak.InterfaceC1186e;
import ak.InterfaceC1192k;
import dk.AbstractC3018n;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class a extends O0 implements d {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9270b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final C5435f f9271c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1192k f9272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(InterfaceC1183b interfaceC1183b, AbstractC0744z receiverType, C5435f c5435f) {
        super(receiverType);
        Intrinsics.d(receiverType, "receiverType");
        this.f9272d = (AbstractC3018n) interfaceC1183b;
        this.f9271c = c5435f;
    }

    public final C5435f b3() {
        switch (this.f9270b) {
        }
        return this.f9271c;
    }

    public final String toString() {
        switch (this.f9270b) {
            case 0:
                return getType() + ": Ctx { " + ((InterfaceC1186e) this.f9272d) + " }";
            default:
                return "Cxt { " + ((AbstractC3018n) this.f9272d) + " }";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(InterfaceC1186e interfaceC1186e, AbstractC0744z receiverType, C5435f c5435f) {
        super(receiverType);
        Intrinsics.d(receiverType, "receiverType");
        this.f9272d = interfaceC1186e;
        this.f9271c = c5435f;
    }
}
