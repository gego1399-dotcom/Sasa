package i5;

import A2.k;
import Gl.C0406c;
import Gl.w;
import androidx.room.I;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: i5.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3698a extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46942c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f46943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3698a(b bVar, int i10) {
        super(0);
        this.f46942c = i10;
        this.f46943d = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f46942c;
        b bVar = this.f46943d;
        switch (i10) {
            case 0:
                C0406c c0406c = C0406c.n;
                return k.N(bVar.f46949f);
            default:
                String f6 = bVar.f46949f.f("Content-Type");
                if (f6 == null) {
                    return null;
                }
                Pattern pattern = w.f5991d;
                return I.s1(f6);
        }
    }
}
