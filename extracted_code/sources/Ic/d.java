package Ic;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.talabat.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d extends Z1.a {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Chip f7808q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Chip chip, Chip chip2) {
        super(chip2);
        this.f7808q = chip;
    }

    @Override // Z1.a
    public final void m(ArrayList arrayList) {
        f fVar;
        arrayList.add(0);
        Rect rect = Chip.f31237w;
        Chip chip = this.f7808q;
        if (!chip.c() || (fVar = chip.f31240e) == null || !fVar.f7822L || chip.f31243h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // Z1.a
    public final void p(int i10, S1.f fVar) {
        Rect closeIconTouchBoundsInt;
        AccessibilityNodeInfo accessibilityNodeInfo = fVar.f14924a;
        if (i10 != 1) {
            accessibilityNodeInfo.setContentDescription("");
            accessibilityNodeInfo.setBoundsInParent(Chip.f31237w);
            return;
        }
        Chip chip = this.f7808q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            accessibilityNodeInfo.setContentDescription(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        closeIconTouchBoundsInt = chip.getCloseIconTouchBoundsInt();
        accessibilityNodeInfo.setBoundsInParent(closeIconTouchBoundsInt);
        fVar.b(S1.c.f14910e);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }
}
