package Bk;

import ak.InterfaceC1160D;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import dk.AbstractC3003C;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import zk.C5434e;
import zk.C5435f;

/* renamed from: Bk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0201b implements InterfaceC0202c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0201b f2098b = new C0201b(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0201b f2099c = new C0201b(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C0201b f2100d = new C0201b(2);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2101a;

    public /* synthetic */ C0201b(int i10) {
        this.f2101a = i10;
    }

    public static String b(InterfaceC1188g interfaceC1188g) {
        String str;
        C5435f name = interfaceC1188g.getName();
        Intrinsics.c(name, "descriptor.name");
        String I10 = com.bumptech.glide.c.I(name);
        if (!(interfaceC1188g instanceof InterfaceC1173Q)) {
            InterfaceC1191j j10 = interfaceC1188g.j();
            Intrinsics.c(j10, "descriptor.containingDeclaration");
            if (j10 instanceof InterfaceC1186e) {
                str = b((InterfaceC1188g) j10);
            } else if (j10 instanceof InterfaceC1160D) {
                C5434e i10 = ((AbstractC3003C) ((InterfaceC1160D) j10)).f42759e.i();
                Intrinsics.c(i10, "descriptor.fqName.toUnsafe()");
                str = com.bumptech.glide.c.J(i10.e());
            } else {
                str = null;
            }
            if (str != null && !Intrinsics.areEqual(str, "")) {
                return str + '.' + I10;
            }
        }
        return I10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [ak.g, ak.j] */
    /* JADX WARN: Type inference failed for: r2v8, types: [ak.j] */
    /* JADX WARN: Type inference failed for: r2v9, types: [ak.j] */
    @Override // Bk.InterfaceC0202c
    public final String a(InterfaceC1188g interfaceC1188g, t tVar) {
        switch (this.f2101a) {
            case 0:
                if (interfaceC1188g instanceof InterfaceC1173Q) {
                    C5435f name = ((InterfaceC1173Q) interfaceC1188g).getName();
                    Intrinsics.c(name, "classifier.name");
                    return tVar.O(name, false);
                }
                C5434e g8 = Ck.f.g(interfaceC1188g);
                Intrinsics.c(g8, "getFqName(classifier)");
                return tVar.o(com.bumptech.glide.c.J(g8.e()));
            case 1:
                if (interfaceC1188g instanceof InterfaceC1173Q) {
                    C5435f name2 = ((InterfaceC1173Q) interfaceC1188g).getName();
                    Intrinsics.c(name2, "classifier.name");
                    return tVar.O(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(interfaceC1188g.getName());
                    interfaceC1188g = interfaceC1188g.j();
                } while (interfaceC1188g instanceof InterfaceC1186e);
                return com.bumptech.glide.c.J(new kotlin.collections.C(arrayList));
            default:
                return b(interfaceC1188g);
        }
    }
}
