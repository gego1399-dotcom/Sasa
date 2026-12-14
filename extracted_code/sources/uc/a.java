package Uc;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import za.i;

/* loaded from: classes3.dex */
public final class a extends i {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16203k;

    /* renamed from: l, reason: collision with root package name */
    public final SideSheetBehavior f16204l;

    public /* synthetic */ a(SideSheetBehavior sideSheetBehavior, int i10) {
        this.f16203k = i10;
        this.f16204l = sideSheetBehavior;
    }

    @Override // za.i
    public final int B(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f16203k) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // za.i
    public final int F() {
        switch (this.f16203k) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f16204l;
                return Math.max(0, sideSheetBehavior.n + sideSheetBehavior.f31374o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f16204l;
                return Math.max(0, (sideSheetBehavior2.m - sideSheetBehavior2.f31373l) - sideSheetBehavior2.f31374o);
        }
    }

    @Override // za.i
    public final int H() {
        switch (this.f16203k) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f16204l;
                return (-sideSheetBehavior.f31373l) - sideSheetBehavior.f31374o;
            default:
                return this.f16204l.m;
        }
    }

    @Override // za.i
    public final int J() {
        switch (this.f16203k) {
            case 0:
                return this.f16204l.f31374o;
            default:
                return this.f16204l.m;
        }
    }

    @Override // za.i
    public final int L() {
        switch (this.f16203k) {
            case 0:
                return -this.f16204l.f31373l;
            default:
                return F();
        }
    }

    @Override // za.i
    public final int M(View view) {
        switch (this.f16203k) {
            case 0:
                return view.getRight() + this.f16204l.f31374o;
            default:
                return view.getLeft() - this.f16204l.f31374o;
        }
    }

    @Override // za.i
    public final int N(CoordinatorLayout coordinatorLayout) {
        switch (this.f16203k) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // za.i
    public final int Q() {
        switch (this.f16203k) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // za.i
    public final boolean V(float f6) {
        switch (this.f16203k) {
            case 0:
                if (f6 > BitmapDescriptorFactory.HUE_RED) {
                }
                break;
            default:
                if (f6 < BitmapDescriptorFactory.HUE_RED) {
                }
                break;
        }
        return false;
    }

    @Override // za.i
    public final boolean X(View view) {
        switch (this.f16203k) {
            case 0:
                if (view.getRight() < (F() - H()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (F() + this.f16204l.m) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // za.i
    public final boolean Z(float f6, float f10) {
        switch (this.f16203k) {
            case 0:
                if (Math.abs(f6) <= Math.abs(f10) || Math.abs(f6) <= ServiceStarter.ERROR_UNKNOWN) {
                }
                break;
            default:
                if (Math.abs(f6) <= Math.abs(f10) || Math.abs(f6) <= ServiceStarter.ERROR_UNKNOWN) {
                }
                break;
        }
        return false;
    }

    @Override // za.i
    public final int g(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f16203k) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // za.i
    public final float h(int i10) {
        switch (this.f16203k) {
            case 0:
                float H4 = H();
                return (i10 - H4) / (F() - H4);
            default:
                float f6 = this.f16204l.m;
                return (f6 - i10) / (f6 - F());
        }
    }

    @Override // za.i
    public final boolean o0(View view, float f6) {
        switch (this.f16203k) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.f16204l;
                float abs = Math.abs((f6 * sideSheetBehavior.f31372k) + left);
                sideSheetBehavior.getClass();
                if (abs > 0.5f) {
                }
                break;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.f16204l;
                float abs2 = Math.abs((f6 * sideSheetBehavior2.f31372k) + right);
                sideSheetBehavior2.getClass();
                if (abs2 > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // za.i
    public final void s0(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        switch (this.f16203k) {
            case 0:
                marginLayoutParams.leftMargin = i10;
                break;
            default:
                marginLayoutParams.rightMargin = i10;
                break;
        }
    }

    @Override // za.i
    public final void t0(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        switch (this.f16203k) {
            case 0:
                if (i10 <= this.f16204l.m) {
                    marginLayoutParams.leftMargin = i11;
                    break;
                }
                break;
            default:
                int i12 = this.f16204l.m;
                if (i10 <= i12) {
                    marginLayoutParams.rightMargin = i12 - i10;
                    break;
                }
                break;
        }
    }
}
