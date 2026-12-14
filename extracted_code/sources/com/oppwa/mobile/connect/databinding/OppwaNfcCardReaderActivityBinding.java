package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppwaNfcCardReaderActivityBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39523a;

    private OppwaNfcCardReaderActivityBinding(ConstraintLayout constraintLayout) {
        this.f39523a = constraintLayout;
    }

    public static OppwaNfcCardReaderActivityBinding bind(View view) {
        if (view != null) {
            return new OppwaNfcCardReaderActivityBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppwaNfcCardReaderActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaNfcCardReaderActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_nfc_card_reader_activity, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39523a;
    }
}
