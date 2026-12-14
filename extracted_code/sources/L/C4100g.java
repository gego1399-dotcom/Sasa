package l;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* renamed from: l.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C4100g {

    /* renamed from: a, reason: collision with root package name */
    public final C4097d f51108a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51109b;

    public C4100g(Context context) {
        this(context, DialogInterfaceC4101h.e(context, 0));
    }

    public DialogInterfaceC4101h create() {
        C4097d c4097d = this.f51108a;
        DialogInterfaceC4101h dialogInterfaceC4101h = new DialogInterfaceC4101h(c4097d.f51064a, this.f51109b);
        View view = c4097d.f51068e;
        C4099f c4099f = dialogInterfaceC4101h.f51110g;
        if (view != null) {
            c4099f.f51104w = view;
        } else {
            CharSequence charSequence = c4097d.f51067d;
            if (charSequence != null) {
                c4099f.f51088d = charSequence;
                TextView textView = c4099f.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c4097d.f51066c;
            if (drawable != null) {
                c4099f.f51101s = drawable;
                ImageView imageView = c4099f.f51102t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c4099f.f51102t.setImageDrawable(drawable);
                }
            }
        }
        String str = c4097d.f51069f;
        if (str != null) {
            c4099f.f51089e = str;
            TextView textView2 = c4099f.f51103v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        CharSequence charSequence2 = c4097d.f51070g;
        if (charSequence2 != null) {
            c4099f.c(-1, charSequence2, c4097d.f51071h);
        }
        CharSequence charSequence3 = c4097d.f51072i;
        if (charSequence3 != null) {
            c4099f.c(-2, charSequence3, c4097d.f51073j);
        }
        if (c4097d.m != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c4097d.f51065b.inflate(c4099f.f51079A, (ViewGroup) null);
            int i10 = c4097d.f51077p ? c4099f.f51080B : c4099f.f51081C;
            ListAdapter listAdapter = c4097d.m;
            if (listAdapter == null) {
                listAdapter = new C4098e(c4097d.f51064a, i10, R.id.text1, null);
            }
            c4099f.f51105x = listAdapter;
            c4099f.f51106y = c4097d.f51078q;
            if (c4097d.n != null) {
                alertController$RecycleListView.setOnItemClickListener(new C4096c(c4097d, c4099f));
            }
            if (c4097d.f51077p) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c4099f.f51090f = alertController$RecycleListView;
        }
        View view2 = c4097d.f51076o;
        if (view2 != null) {
            c4099f.f51091g = view2;
            c4099f.f51092h = false;
        }
        dialogInterfaceC4101h.setCancelable(true);
        dialogInterfaceC4101h.setCanceledOnTouchOutside(true);
        dialogInterfaceC4101h.setOnCancelListener(c4097d.f51074k);
        dialogInterfaceC4101h.setOnDismissListener(null);
        q.l lVar = c4097d.f51075l;
        if (lVar != null) {
            dialogInterfaceC4101h.setOnKeyListener(lVar);
        }
        return dialogInterfaceC4101h;
    }

    public Context getContext() {
        return this.f51108a.f51064a;
    }

    public C4100g setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
        C4097d c4097d = this.f51108a;
        c4097d.f51072i = c4097d.f51064a.getText(i10);
        c4097d.f51073j = onClickListener;
        return this;
    }

    public C4100g setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
        C4097d c4097d = this.f51108a;
        c4097d.f51070g = c4097d.f51064a.getText(i10);
        c4097d.f51071h = onClickListener;
        return this;
    }

    public C4100g setTitle(CharSequence charSequence) {
        this.f51108a.f51067d = charSequence;
        return this;
    }

    public C4100g setView(View view) {
        this.f51108a.f51076o = view;
        return this;
    }

    public C4100g(Context context, int i10) {
        this.f51108a = new C4097d(new ContextThemeWrapper(context, DialogInterfaceC4101h.e(context, i10)));
        this.f51109b = i10;
    }
}
