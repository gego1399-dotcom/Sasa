package Gl;

import Uj.Q;
import Uj.T;
import Uj.s0;
import b2.C1436I;
import dl.Y;
import java.io.File;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: Gl.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0418o extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5964c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5965d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0418o(int i10, Object obj) {
        super(0);
        this.f5964c = i10;
        this.f5965d = obj;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        switch (this.f5964c) {
            case 0:
                return (List) this.f5965d;
            case 1:
                try {
                    return (List) ((Lambda) this.f5965d).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return CollectionsKt.emptyList();
                }
            case 2:
                C0419p c0419p = ((Kl.n) this.f5965d).f9335e;
                Intrinsics.checkNotNull(c0419p);
                List<Certificate> a2 = c0419p.a();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(a2, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                for (Certificate certificate : a2) {
                    Intrinsics.b(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case 3:
                return s0.a(((Uj.F) this.f5965d).d());
            case 4:
                return new Uj.K((Uj.L) this.f5965d);
            case 5:
                return new Q((T) this.f5965d);
            case 6:
                Object obj = C1436I.f22663e;
                File file = (File) this.f5965d;
                synchronized (obj) {
                    C1436I.f22662d.remove(file.getAbsolutePath());
                }
                return Unit.INSTANCE;
            case 7:
                ((Y) this.f5965d).dispose();
                return Unit.INSTANCE;
            default:
                File file2 = (File) ((Function0) this.f5965d).invoke();
                if (Intrinsics.areEqual(FilesKt.a0(file2), "preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    Intrinsics.c(absoluteFile, "file.absoluteFile");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0418o(Function0 function0) {
        super(0);
        this.f5964c = 1;
        this.f5965d = (Lambda) function0;
    }
}
