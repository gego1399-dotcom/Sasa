package mobi.foo.benefitinapp.activity;

import Al.a;
import Dl.e;
import Dl.f;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.talabat.R;

/* loaded from: classes4.dex */
public class TransactionStatusActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    public TextView f52113a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f52114b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f52115c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f52116d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f52117e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f52118f;

    /* renamed from: g, reason: collision with root package name */
    public String f52119g;

    /* renamed from: h, reason: collision with root package name */
    public String f52120h;

    /* renamed from: i, reason: collision with root package name */
    public String f52121i;

    /* renamed from: j, reason: collision with root package name */
    public String f52122j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f52123k = false;

    /* renamed from: l, reason: collision with root package name */
    public String f52124l;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_transaction_status);
        this.f52123k = getIntent().getBooleanExtra("isSuccess", false);
        this.f52124l = getIntent().getStringExtra("failedMessage");
        this.f52119g = getIntent().getStringExtra("amount");
        this.f52120h = getIntent().getStringExtra("merchant");
        this.f52121i = getIntent().getStringExtra("currency");
        this.f52122j = getIntent().getStringExtra("cardNumber");
        this.f52118f = (ImageView) findViewById(R.id.success_icon);
        this.f52116d = (TextView) findViewById(R.id.transaction_success_text);
        this.f52117e = (TextView) findViewById(R.id.transaction_message);
        this.f52113a = (TextView) findViewById(R.id.amount_text_view);
        this.f52114b = (TextView) findViewById(R.id.merchant_text_view);
        this.f52115c = (TextView) findViewById(R.id.card_used_text_view);
        if (this.f52123k) {
            this.f52118f.setImageResource(2131230853);
            this.f52116d.setText(getString(R.string.transaction_completed));
        } else {
            String str = this.f52124l;
            if (str != null && !str.isEmpty()) {
                this.f52117e.setText(this.f52124l);
            }
            this.f52118f.setImageResource(2131231065);
            this.f52116d.setText(getString(R.string.transaction_failed));
        }
        String str2 = this.f52119g;
        if (str2 != null && !str2.isEmpty()) {
            TextView textView = this.f52113a;
            StringBuilder sb2 = new StringBuilder();
            Context baseContext = getBaseContext();
            String str3 = this.f52121i;
            e eVar = f.f3597a;
            sb2.append(eVar.containsKey(str3) ? baseContext.getString(((a) eVar.get(str3)).f953a) : null);
            sb2.append(" ");
            sb2.append(this.f52119g);
            textView.setText(sb2.toString());
        }
        String str4 = this.f52120h;
        if (str4 != null && !str4.isEmpty()) {
            this.f52114b.setText(this.f52120h);
        }
        String str5 = this.f52122j;
        if (str5 == null || str5.isEmpty()) {
            return;
        }
        this.f52115c.setText(getString(R.string.card_used) + " x" + this.f52122j.substring(12) + " - ");
    }
}
