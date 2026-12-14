package A1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final float f414a;

    /* renamed from: b, reason: collision with root package name */
    public final float f415b;

    /* renamed from: c, reason: collision with root package name */
    public final float f416c;

    /* renamed from: d, reason: collision with root package name */
    public final float f417d;

    /* renamed from: e, reason: collision with root package name */
    public final int f418e;

    public g(Context context, XmlPullParser xmlPullParser) {
        this.f414a = Float.NaN;
        this.f415b = Float.NaN;
        this.f416c = Float.NaN;
        this.f417d = Float.NaN;
        this.f418e = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), q.f516i);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                int resourceId = obtainStyledAttributes.getResourceId(index, this.f418e);
                this.f418e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new m().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == 1) {
                this.f417d = obtainStyledAttributes.getDimension(index, this.f417d);
            } else if (index == 2) {
                this.f415b = obtainStyledAttributes.getDimension(index, this.f415b);
            } else if (index == 3) {
                this.f416c = obtainStyledAttributes.getDimension(index, this.f416c);
            } else if (index == 4) {
                this.f414a = obtainStyledAttributes.getDimension(index, this.f414a);
            }
        }
        obtainStyledAttributes.recycle();
    }
}
