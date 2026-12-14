package P4;

import C2.T;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4696b;
import r4.InterfaceC4697c;
import s4.C4779g;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements InterfaceC4696b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12319a;

    public /* synthetic */ q(Context context) {
        this.f12319a = context;
    }

    @Override // r4.InterfaceC4696b
    public InterfaceC4697c a(T t9) {
        String str = (String) t9.f2315d;
        Hh.H callback = (Hh.H) t9.f2316e;
        Intrinsics.d(callback, "callback");
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        return new C4779g(this.f12319a, str, callback, true, true);
    }
}
