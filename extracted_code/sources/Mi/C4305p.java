package mi;

import android.hardware.display.DisplayManager;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: mi.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4305p implements DisplayManager.DisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f52053a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DisplayManager f52054b;

    public C4305p(ArrayList arrayList, DisplayManager displayManager) {
        this.f52053a = arrayList;
        this.f52054b = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i10) {
        Iterator it = this.f52053a.iterator();
        while (it.hasNext()) {
            ((DisplayManager.DisplayListener) it.next()).onDisplayAdded(i10);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i10) {
        if (this.f52054b.getDisplay(i10) == null) {
            return;
        }
        Iterator it = this.f52053a.iterator();
        while (it.hasNext()) {
            ((DisplayManager.DisplayListener) it.next()).onDisplayChanged(i10);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i10) {
        Iterator it = this.f52053a.iterator();
        while (it.hasNext()) {
            ((DisplayManager.DisplayListener) it.next()).onDisplayRemoved(i10);
        }
    }
}
