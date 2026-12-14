package Dc;

import R1.C0747b;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class i extends C0747b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3511e;

    public /* synthetic */ i(int i10, Object obj) {
        this.f3510d = i10;
        this.f3511e = obj;
    }

    @Override // R1.C0747b
    public void d(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f3510d) {
            case 2:
                super.d(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f3511e).f31344a);
                break;
            default:
                super.d(view, accessibilityEvent);
                break;
        }
    }

    @Override // R1.C0747b
    public final void e(View view, S1.f fVar) {
        int i10;
        int i11 = this.f3510d;
        Object obj = this.f3511e;
        View.AccessibilityDelegate accessibilityDelegate = this.f13131a;
        switch (i11) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = fVar.f14924a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                if (((m) obj).f3522k) {
                    fVar.a(1048576);
                    accessibilityNodeInfo.setDismissable(true);
                    break;
                } else {
                    accessibilityNodeInfo.setDismissable(false);
                    break;
                }
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = fVar.f14924a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i12 = MaterialButtonToggleGroup.f31201k;
                if (view instanceof MaterialButton) {
                    int i13 = 0;
                    for (int i14 = 0; i14 < materialButtonToggleGroup.getChildCount(); i14++) {
                        if (materialButtonToggleGroup.getChildAt(i14) == view) {
                            i10 = i13;
                            accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i10, 1, false, ((MaterialButton) view).isChecked()));
                            break;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i14) instanceof MaterialButton) && materialButtonToggleGroup.c(i14)) {
                                i13++;
                            }
                        }
                    }
                }
                i10 = -1;
                accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, i10, 1, false, ((MaterialButton) view).isChecked()));
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo3 = fVar.f14924a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo3.setCheckable(checkableImageButton.f31345b);
                accessibilityNodeInfo3.setChecked(checkableImageButton.f31344a);
                break;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo4 = fVar.f14924a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                accessibilityNodeInfo4.setCheckable(((NavigationMenuItemView) obj).f31357x);
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo5 = fVar.f14924a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo5);
                com.google.android.material.datepicker.k kVar = (com.google.android.material.datepicker.k) obj;
                accessibilityNodeInfo5.setHintText(kVar.f31298O.getVisibility() == 0 ? kVar.getString(R.string.mtrl_picker_toggle_to_year_selection) : kVar.getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
        }
    }

    @Override // R1.C0747b
    public boolean h(View view, int i10, Bundle bundle) {
        switch (this.f3510d) {
            case 0:
                if (i10 == 1048576) {
                    m mVar = (m) this.f3511e;
                    if (mVar.f3522k) {
                        mVar.cancel();
                        break;
                    }
                }
                break;
        }
        return super.h(view, i10, bundle);
    }
}
