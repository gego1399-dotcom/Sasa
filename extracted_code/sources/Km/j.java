package Km;

import com.google.android.recaptcha.internal.C2448i2;
import com.google.android.recaptcha.internal.C2459j4;
import com.google.android.recaptcha.internal.C2565v3;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.E3;
import com.google.android.recaptcha.internal.L6;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dl.G;
import dl.J;
import dl.N;
import dl.W;
import il.o;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import kl.C4061e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class j extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9371j = 0;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f9372k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f9373l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Lm.d dVar, k kVar, k kVar2, long j10, Continuation continuation) {
        super(2, continuation);
        this.f9373l = dVar;
        this.m = kVar;
        this.n = kVar2;
        this.f9372k = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9371j) {
            case 0:
                return new j((Lm.d) this.f9373l, (k) this.m, (k) this.n, this.f9372k, continuation);
            default:
                j jVar = new j((L6) this.m, (C2448i2) this.n, this.f9372k, continuation);
                jVar.f9373l = obj;
                return jVar;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9371j) {
            case 0:
                return ((j) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((j) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        String absolutePath;
        int i10 = this.f9371j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                Lm.d dVar = (Lm.d) this.f9373l;
                String str = dVar.f9914a;
                if (dVar.f9915b) {
                    absolutePath = StringsKt.N1(str, "file://");
                } else {
                    URL url = URI.create(str).toURL();
                    Intrinsics.c(url, "toURL(...)");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    InputStream openStream = url.openStream();
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int read = openStream.read(bArr);
                            Integer valueOf = Integer.valueOf(read);
                            if (read <= 0) {
                                valueOf = null;
                            }
                            if (valueOf != null) {
                                byteArrayOutputStream.write(bArr, 0, valueOf.intValue());
                            } else {
                                Unit unit = Unit.INSTANCE;
                                openStream.close();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                Intrinsics.c(byteArray, "toByteArray(...)");
                                File createTempFile = File.createTempFile(RemoteMessageConst.Notification.SOUND, "");
                                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                                try {
                                    fileOutputStream.write(byteArray);
                                    createTempFile.deleteOnExit();
                                    fileOutputStream.close();
                                    Intrinsics.checkNotNull(createTempFile);
                                    absolutePath = createTempFile.getAbsolutePath();
                                    Intrinsics.c(absolutePath, "getAbsolutePath(...)");
                                } finally {
                                }
                            }
                        }
                    } finally {
                    }
                }
                String str2 = absolutePath;
                k kVar = (k) this.m;
                il.d dVar2 = kVar.f9376c;
                C4061e c4061e = W.f42970a;
                J.x(dVar2, o.f47249a, null, new i(kVar, str2, (k) this.n, (Lm.d) this.f9373l, this.f9372k, null), 2);
                return Unit.INSTANCE;
            default:
                ResultKt.a(obj);
                C2584x4 c2584x4 = (C2584x4) this.f9373l;
                L6 l62 = (L6) this.m;
                C2448i2 c2448i2 = (C2448i2) this.n;
                long j10 = this.f9372k;
                synchronized (c2584x4) {
                    try {
                        N n = (N) l62.f31833e;
                        if (n != null) {
                            if (n.S()) {
                            }
                        }
                        l62.f31833e = J.e(((E3) l62.f31834f).f31632b, null, new C2459j4(c2584x4, l62, c2448i2, j10, null), 3);
                        J.e(((E3) l62.f31834f).f31632b, null, new C2565v3(l62, c2584x4, (Continuation) null), 3);
                    } finally {
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(L6 l62, C2448i2 c2448i2, long j10, Continuation continuation) {
        super(2, continuation);
        this.m = l62;
        this.n = c2448i2;
        this.f9372k = j10;
    }
}
