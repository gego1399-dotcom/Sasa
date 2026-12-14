package Ic;

import Nc.g;
import Nc.h;
import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final class b extends k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7805a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7806b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f7805a = i10;
        this.f7806b = obj;
    }

    private final void b0(int i10) {
    }

    @Override // kotlin.jvm.internal.k
    public final void M(int i10) {
        switch (this.f7805a) {
            case 0:
                break;
            default:
                h hVar = (h) this.f7806b;
                hVar.f10819d = true;
                g gVar = (g) hVar.f10820e.get();
                if (gVar != null) {
                    f fVar = (f) gVar;
                    fVar.x();
                    fVar.invalidateSelf();
                    break;
                }
                break;
        }
    }

    @Override // kotlin.jvm.internal.k
    public final void N(Typeface typeface, boolean z5) {
        switch (this.f7805a) {
            case 0:
                Chip chip = (Chip) this.f7806b;
                f fVar = chip.f31240e;
                chip.setText(fVar.f7864s1 ? fVar.f7816F : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z5) {
                    h hVar = (h) this.f7806b;
                    hVar.f10819d = true;
                    g gVar = (g) hVar.f10820e.get();
                    if (gVar != null) {
                        f fVar2 = (f) gVar;
                        fVar2.x();
                        fVar2.invalidateSelf();
                        break;
                    }
                }
                break;
        }
    }
}
