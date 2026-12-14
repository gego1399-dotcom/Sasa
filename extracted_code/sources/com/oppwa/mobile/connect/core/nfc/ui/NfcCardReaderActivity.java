package com.oppwa.mobile.connect.core.nfc.ui;

import Dc.m;
import Na.Q;
import T2.p;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.R;
import com.oppwa.mobile.connect.core.nfc.EmvCardParser;
import com.oppwa.mobile.connect.core.nfc.NfcUtils;
import com.oppwa.mobile.connect.core.nfc.exception.EmvCardParserException;
import com.oppwa.mobile.connect.core.nfc.model.CardDetails;
import com.oppwa.mobile.connect.databinding.OppwaNfcBottomSheetDialogBinding;
import com.oppwa.mobile.connect.databinding.OppwaNfcCardReaderActivityBinding;
import com.oppwa.mobile.connect.utils.Logger;
import l.AbstractActivityC4104k;

/* loaded from: classes4.dex */
public class NfcCardReaderActivity extends AbstractActivityC4104k {

    /* renamed from: a, reason: collision with root package name */
    protected m f39463a;

    /* renamed from: b, reason: collision with root package name */
    private EmvCardParser f39464b;

    /* renamed from: c, reason: collision with root package name */
    private OppwaNfcBottomSheetDialogBinding f39465c;

    /* renamed from: d, reason: collision with root package name */
    private NfcAdapter f39466d;

    /* renamed from: e, reason: collision with root package name */
    private CardDetails f39467e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        startActivity(NfcUtils.getNfcSettingsIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (this.f39467e == null) {
            Logger.error("NFCCardReader", "Card details are not found.");
            a(R.string.oppwa_nfc_card_reader_error_generic);
        } else {
            Logger.info("NFCCardReader", "Card has been read.");
            setResult(-1, new Intent().putExtra("com.oppwa.mobile.connect.core.nfc.ui.EXTRA_CARD_DETAILS", this.f39467e));
            a(this.f39467e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        a(R.string.oppwa_nfc_card_reader_helper_description, R.color.oppwa_nfc_info_text_color, 0L);
    }

    private void d() {
        OppwaNfcBottomSheetDialogBinding inflate = OppwaNfcBottomSheetDialogBinding.inflate(getLayoutInflater());
        this.f39465c = inflate;
        inflate.enableNfcButton.setOnClickListener(new Q(9, this));
        m mVar = new m(this, 0);
        mVar.f3524o = mVar.getContext().getTheme().obtainStyledAttributes(new int[]{com.talabat.R.attr.enableEdgeToEdge}).getBoolean(0, false);
        this.f39463a = mVar;
        mVar.setContentView(this.f39465c.getRoot());
        this.f39463a.setOnDismissListener(new b(0, this));
        if (Build.VERSION.SDK_INT == 26) {
            this.f39465c.getRoot().getLayoutParams().height = getResources().getDisplayMetrics().heightPixels;
            this.f39465c.bottomSheetHandler.setVisibility(8);
            m mVar2 = this.f39463a;
            if (mVar2.f3518g == null) {
                mVar2.e();
            }
            mVar2.f3518g.J(3);
            m mVar3 = this.f39463a;
            if (mVar3.f3518g == null) {
                mVar3.e();
            }
            mVar3.f3518g.f31153K = false;
        }
    }

    private void e() {
        this.f39465c.helperImage.setVisibility(4);
        this.f39465c.enableNfcButton.setVisibility(0);
        a(R.string.oppwa_nfc_card_reader_enable_nfc_description, R.color.oppwa_nfc_info_text_color, 0L);
        a(this.f39465c.enableNfcButton.getBackground());
    }

    private void f() {
        this.f39465c.enableNfcButton.setVisibility(8);
        this.f39465c.helperImage.setVisibility(0);
        a(this.f39465c.helperImage.getDrawable());
        a(R.string.oppwa_nfc_card_reader_helper_description, R.color.oppwa_nfc_info_text_color, 3000L);
    }

    private void g() {
        this.f39465c.helperImage.setVisibility(4);
        this.f39465c.progressImage.setVisibility(0);
        a(this.f39465c.progressImage.getDrawable());
        AlphaAnimation alphaAnimation = new AlphaAnimation(BitmapDescriptorFactory.HUE_RED, 1.0f);
        alphaAnimation.setDuration(1500L);
        alphaAnimation.setRepeatMode(2);
        alphaAnimation.setRepeatCount(-1);
        this.f39465c.infoText.setText(R.string.oppwa_nfc_card_reader_progress_description);
        this.f39465c.infoText.startAnimation(alphaAnimation);
    }

    @Override // androidx.fragment.app.N, e.n, E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(this);
        this.f39466d = defaultAdapter;
        if (defaultAdapter == null) {
            Logger.error("NFCCardReader", "NFC adapter not available.");
            finish();
        } else {
            setContentView(OppwaNfcCardReaderActivityBinding.inflate(getLayoutInflater()).getRoot());
            d();
        }
    }

    @Override // e.n, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if ("android.nfc.action.TAG_DISCOVERED".equals(intent.getAction())) {
            g();
            new Thread(new p(22, this, intent)).start();
        }
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f39466d.disableForegroundDispatch(this);
    }

    @Override // androidx.fragment.app.N, android.app.Activity
    public void onResume() {
        super.onResume();
        a(this.f39466d);
        if (!NfcUtils.isNfcEnabled(this.f39466d)) {
            e();
        } else if (this.f39465c.progressImage.getVisibility() != 0) {
            f();
        }
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f39463a.show();
    }

    @Override // l.AbstractActivityC4104k, androidx.fragment.app.N, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f39463a.hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Intent intent) {
        a((Tag) intent.getParcelableExtra("android.nfc.extra.TAG"));
    }

    private void a(Tag tag) {
        String str;
        try {
            this.f39467e = a().parse(tag);
            runOnUiThread(new a(this, 1));
        } catch (EmvCardParserException e10) {
            if (e10.getMessage() != null) {
                str = e10.getMessage();
            } else {
                str = "Parsing error.";
            }
            Logger.error("NFCCardReader", str, e10);
            runOnUiThread(new p(21, this, e10));
        }
    }

    private void b(Drawable drawable) {
        if (drawable instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) drawable).stop();
        }
    }

    private int b(String str) {
        if ("Tag was lost.".equals(str)) {
            return R.string.oppwa_nfc_card_reader_error_card_removed_too_fast;
        }
        return R.string.oppwa_nfc_card_reader_error_generic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(EmvCardParserException emvCardParserException) {
        a(b(emvCardParserException.getMessage()));
    }

    private EmvCardParser a() {
        if (this.f39464b == null) {
            this.f39464b = new EmvCardParser(getApplicationContext());
        }
        return this.f39464b;
    }

    private void a(int i10) {
        this.f39465c.progressImage.setVisibility(4);
        this.f39465c.helperImage.setVisibility(0);
        a(i10, R.color.oppwa_nfc_error_text_color, 0L);
        new Handler().postDelayed(new a(this, 2), 2000L);
    }

    private void a(CardDetails cardDetails) {
        b(this.f39465c.progressImage.getDrawable());
        this.f39465c.helperImage.setVisibility(4);
        this.f39465c.progressImage.setVisibility(4);
        this.f39465c.resultLayout.setVisibility(0);
        this.f39465c.infoText.clearAnimation();
        this.f39465c.infoText.setVisibility(8);
        this.f39465c.cardNumber.setText(a(cardDetails.getPan()));
        if (cardDetails.getExpiryMonth() != null && cardDetails.getExpiryYear() != null) {
            this.f39465c.cardExpiryDate.setText(a(cardDetails.getExpiryMonth(), cardDetails.getExpiryYear()));
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(BitmapDescriptorFactory.HUE_RED, 1.0f);
        alphaAnimation.setDuration(500L);
        this.f39465c.resultLayout.startAnimation(alphaAnimation);
        new Handler().postDelayed(new a(this, 0), 2500L);
    }

    private void a(Drawable drawable) {
        if (drawable instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) drawable).start();
        }
    }

    private void a(NfcAdapter nfcAdapter) {
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, getClass()).addFlags(536870912), Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        try {
            new IntentFilter("android.nfc.action.NDEF_DISCOVERED").addDataType("*/*");
        } catch (IntentFilter.MalformedMimeTypeException e10) {
            Logger.error("NFCCardReader", "Failed to add data type into IntentFilter.", e10);
        }
        nfcAdapter.enableForegroundDispatch(this, activity, null, null);
    }

    private String a(String str) {
        return str.replaceAll(".{4}(?!$)", "$0   ");
    }

    private String a(String str, String str2) {
        return String.format(getString(R.string.oppwa_nfc_card_reader_expiry_date_template), str, str2);
    }

    private void a(int i10, int i11, long j10) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(BitmapDescriptorFactory.HUE_RED, 1.0f);
        alphaAnimation.setStartOffset(j10);
        alphaAnimation.setDuration(500L);
        this.f39465c.infoText.setTextColor(getResources().getColor(i11, getTheme()));
        this.f39465c.infoText.setText(i10);
        this.f39465c.infoText.startAnimation(alphaAnimation);
    }
}
