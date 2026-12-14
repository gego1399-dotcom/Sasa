package A2;

import A.B;
import android.media.AudioManager;
import f4.C3271a;
import java.util.concurrent.atomic.AtomicBoolean;
import kg.C4044d;
import kg.EnumC4042b;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import og.InterfaceC4519a;
import qg.C4663a;
import z2.C5379e;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f530a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f531b;

    public /* synthetic */ e(int i10, Object obj) {
        this.f530a = i10;
        this.f531b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i10) {
        C5379e c5379e;
        C3271a c3271a;
        switch (this.f530a) {
            case 0:
                g gVar = (g) this.f531b;
                gVar.getClass();
                if (i10 != -3 && i10 != -2) {
                    if (i10 == -1) {
                        gVar.b(-1);
                        gVar.a();
                        gVar.c(1);
                        break;
                    } else if (i10 == 1) {
                        gVar.c(2);
                        gVar.b(1);
                        break;
                    } else {
                        B.s(i10, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i10 != -2 && ((c5379e = gVar.f537d) == null || c5379e.f58881a != 1)) {
                    gVar.c(4);
                    break;
                } else {
                    gVar.b(0);
                    gVar.c(3);
                    break;
                }
            case 1:
                ((Km.f) this.f531b).H(i10);
                break;
            default:
                C4663a c4663a = (C4663a) this.f531b;
                if (!ArraysKt.o0(new Integer[]{-1, -2, -3}).contains(Integer.valueOf(i10))) {
                    if (i10 == 1) {
                        C4044d c4044d = c4663a.f54398f;
                        Intrinsics.checkNotNull(c4044d);
                        if (c4044d.f50698q == EnumC4042b.f50676c && (c3271a = c4663a.f54396d) != null && ((InterfaceC4519a) c3271a.f44544e) != null && ((AtomicBoolean) c3271a.f44546g).get()) {
                            c3271a.e();
                            break;
                        }
                    }
                } else {
                    C3271a c3271a2 = c4663a.f54396d;
                    if (c3271a2 != null && c3271a2.b()) {
                        ((AtomicBoolean) c3271a2.f44545f).set(true);
                        ((AtomicBoolean) c3271a2.f44546g).set(true);
                        break;
                    }
                }
                break;
        }
    }
}
