package A1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f411a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f412b;

    /* renamed from: c, reason: collision with root package name */
    public int f413c;

    public f(ArrayList arrayList) {
        this.f412b = arrayList;
        this.f411a = arrayList.size();
    }

    public void a(int... iArr) {
        for (int i10 : iArr) {
            this.f411a = i10 | this.f411a;
        }
    }

    public void b(String... strArr) {
        this.f412b.addAll(Arrays.asList(strArr));
    }

    public C4.k c() {
        return new C4.k(this.f412b, this.f411a, this.f413c);
    }

    public io.sentry.android.core.internal.threaddump.a d() {
        int i10 = this.f413c;
        if (i10 < 0 || i10 >= this.f411a) {
            return null;
        }
        this.f413c = i10 + 1;
        return (io.sentry.android.core.internal.threaddump.a) this.f412b.get(i10);
    }

    public void e(int i10) {
        this.f413c = i10;
    }

    public f(Context context, XmlPullParser xmlPullParser) {
        this.f412b = new ArrayList();
        this.f413c = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), q.f514g);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f411a = obtainStyledAttributes.getResourceId(index, this.f411a);
            } else if (index == 1) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f413c);
                this.f413c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new m().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        obtainStyledAttributes.recycle();
    }

    public f(int i10) {
        switch (i10) {
            case 3:
                this.f412b = new ArrayList();
                break;
            default:
                this.f411a = 0;
                this.f412b = new ArrayList();
                this.f413c = 1;
                break;
        }
    }
}
