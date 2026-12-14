package Nl;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class m implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final v f10916a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f10917b;

    public m(r rVar, v vVar) {
        this.f10917b = rVar;
        this.f10916a = vVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [Nl.r] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [Nl.b] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Throwable th2;
        EnumC0630b enumC0630b;
        ?? r02 = this.f10917b;
        v vVar = this.f10916a;
        EnumC0630b enumC0630b2 = EnumC0630b.INTERNAL_ERROR;
        ?? r32 = 1;
        IOException e10 = null;
        try {
            try {
                try {
                } catch (Throwable th3) {
                    th2 = th3;
                    r02.a(r32, enumC0630b2, e10);
                    Hl.b.d(vVar);
                    throw th2;
                }
            } catch (IOException e11) {
                e10 = e11;
                enumC0630b = enumC0630b2;
            }
            if (!vVar.a(true, this)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            do {
                try {
                } catch (Throwable th4) {
                    th2 = th4;
                    r32 = enumC0630b2;
                    r02.a(r32, enumC0630b2, e10);
                    Hl.b.d(vVar);
                    throw th2;
                }
            } while (vVar.a(false, this));
            enumC0630b = EnumC0630b.NO_ERROR;
            try {
                enumC0630b2 = EnumC0630b.CANCEL;
                r02.a(enumC0630b, enumC0630b2, null);
                r32 = enumC0630b;
            } catch (IOException e12) {
                e10 = e12;
                enumC0630b2 = EnumC0630b.PROTOCOL_ERROR;
                r02.a(enumC0630b2, enumC0630b2, e10);
                r32 = enumC0630b;
                Hl.b.d(vVar);
                return Unit.INSTANCE;
            }
            Hl.b.d(vVar);
            return Unit.INSTANCE;
        } catch (Throwable th5) {
            th2 = th5;
        }
    }
}
