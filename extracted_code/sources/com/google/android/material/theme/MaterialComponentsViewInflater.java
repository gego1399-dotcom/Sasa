package com.google.android.material.theme;

import Nc.j;
import Pc.a;
import Wc.t;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.E;
import androidx.appcompat.widget.r;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.b;
import com.talabat.R;
import l.C4086E;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public class MaterialComponentsViewInflater extends C4086E {
    @Override // l.C4086E
    public final r a(Context context, AttributeSet attributeSet) {
        return new t(context, attributeSet);
    }

    @Override // l.C4086E
    public final AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // l.C4086E
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // l.C4086E
    public final E d(Context context, AttributeSet attributeSet) {
        a aVar = new a(Yc.a.a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = aVar.getContext();
        TypedArray f6 = j.f(context2, attributeSet, AbstractC5339a.f58510s, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (f6.hasValue(0)) {
            aVar.setButtonTintList(kotlin.jvm.internal.j.G(context2, f6, 0));
        }
        aVar.f12439f = f6.getBoolean(1, false);
        f6.recycle();
        return aVar;
    }

    @Override // l.C4086E
    public final AppCompatTextView e(Context context, AttributeSet attributeSet) {
        return new Xc.a(context, attributeSet);
    }
}
