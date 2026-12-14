package com.oppwa.mobile.connect.databinding;

import B4.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oppwa.mobile.connect.R;

/* loaded from: classes4.dex */
public final class OppwaNfcBottomSheetDialogBinding implements a {

    /* renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f39522a;
    public final AppCompatImageView bottomSheetHandler;
    public final AppCompatTextView cardExpiryDate;
    public final AppCompatImageView cardImage;
    public final AppCompatTextView cardNumber;
    public final AppCompatButton enableNfcButton;
    public final AppCompatImageView helperImage;
    public final AppCompatTextView infoText;
    public final AppCompatImageView progressImage;
    public final ConstraintLayout resultLayout;

    private OppwaNfcBottomSheetDialogBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView2, AppCompatButton appCompatButton, AppCompatImageView appCompatImageView3, AppCompatTextView appCompatTextView3, AppCompatImageView appCompatImageView4, ConstraintLayout constraintLayout2) {
        this.f39522a = constraintLayout;
        this.bottomSheetHandler = appCompatImageView;
        this.cardExpiryDate = appCompatTextView;
        this.cardImage = appCompatImageView2;
        this.cardNumber = appCompatTextView2;
        this.enableNfcButton = appCompatButton;
        this.helperImage = appCompatImageView3;
        this.infoText = appCompatTextView3;
        this.progressImage = appCompatImageView4;
        this.resultLayout = constraintLayout2;
    }

    public static OppwaNfcBottomSheetDialogBinding bind(View view) {
        int i10 = R.id.bottom_sheet_handler;
        AppCompatImageView appCompatImageView = (AppCompatImageView) Qb.a.l(view, i10);
        if (appCompatImageView != null) {
            i10 = R.id.card_expiry_date;
            AppCompatTextView appCompatTextView = (AppCompatTextView) Qb.a.l(view, i10);
            if (appCompatTextView != null) {
                i10 = R.id.card_image;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) Qb.a.l(view, i10);
                if (appCompatImageView2 != null) {
                    i10 = R.id.card_number;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) Qb.a.l(view, i10);
                    if (appCompatTextView2 != null) {
                        i10 = R.id.enable_nfc_button;
                        AppCompatButton appCompatButton = (AppCompatButton) Qb.a.l(view, i10);
                        if (appCompatButton != null) {
                            i10 = R.id.helper_image;
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) Qb.a.l(view, i10);
                            if (appCompatImageView3 != null) {
                                i10 = R.id.info_text;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) Qb.a.l(view, i10);
                                if (appCompatTextView3 != null) {
                                    i10 = R.id.progress_image;
                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) Qb.a.l(view, i10);
                                    if (appCompatImageView4 != null) {
                                        i10 = R.id.result_layout;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) Qb.a.l(view, i10);
                                        if (constraintLayout != null) {
                                            return new OppwaNfcBottomSheetDialogBinding((ConstraintLayout) view, appCompatImageView, appCompatTextView, appCompatImageView2, appCompatTextView2, appCompatButton, appCompatImageView3, appCompatTextView3, appCompatImageView4, constraintLayout);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static OppwaNfcBottomSheetDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppwaNfcBottomSheetDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z5) {
        View inflate = layoutInflater.inflate(R.layout.oppwa_nfc_bottom_sheet_dialog, viewGroup, false);
        if (z5) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // B4.a
    public ConstraintLayout getRoot() {
        return this.f39522a;
    }
}
