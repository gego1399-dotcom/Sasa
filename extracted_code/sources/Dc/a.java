package Dc;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC1371j0;
import androidx.recyclerview.widget.G0;
import androidx.recyclerview.widget.H;
import androidx.recyclerview.widget.M;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3490a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3491b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3492c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3493d;

    public /* synthetic */ a(Object obj, Object obj2, int i10, int i11) {
        this.f3490a = i11;
        this.f3493d = obj;
        this.f3492c = obj2;
        this.f3491b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3490a) {
            case 0:
                ((BottomSheetBehavior) this.f3493d).M((View) this.f3492c, this.f3491b, false);
                break;
            case 1:
                ((TextView) this.f3492c).setTypeface((Typeface) this.f3493d, this.f3491b);
                break;
            case 2:
                H h6 = (H) this.f3492c;
                G0 g02 = h6.f21991e;
                M m = (M) this.f3493d;
                RecyclerView recyclerView = m.f22031r;
                if (recyclerView != null && recyclerView.f22155s && !h6.f21997k && g02.getAbsoluteAdapterPosition() != -1) {
                    AbstractC1371j0 itemAnimator = m.f22031r.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.f()) {
                        ArrayList arrayList = m.f22029p;
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            if (((H) arrayList.get(i10)).f21998l) {
                            }
                        }
                        m.m.onSwiped(g02, this.f3491b);
                        break;
                    }
                    m.f22031r.post(this);
                    break;
                }
                break;
            default:
                ((v.g) this.f3493d).f56525b.onNavigationEvent(this.f3491b, (Bundle) this.f3492c);
                break;
        }
    }

    public a(TextView textView, Typeface typeface, int i10) {
        this.f3490a = 1;
        this.f3492c = textView;
        this.f3493d = typeface;
        this.f3491b = i10;
    }

    public a(int i10, Bundle bundle, v.g gVar) {
        this.f3490a = 3;
        this.f3493d = gVar;
        this.f3491b = i10;
        this.f3492c = bundle;
    }
}
