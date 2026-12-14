package Fd;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import hd.S;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import nc.AbstractC4418u0;

/* loaded from: classes3.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f5144a;

    /* renamed from: b, reason: collision with root package name */
    public final AnalyticsConnector.AnalyticsConnectorListener f5145b;

    public d(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f5145b = analyticsConnectorListener;
        appMeasurementSdk.registerOnMeasurementEventListener(new c(this));
        this.f5144a = new HashSet();
    }

    @Override // Fd.a
    public final AnalyticsConnector.AnalyticsConnectorListener b() {
        return this.f5145b;
    }

    @Override // Fd.a
    public final void c() {
        this.f5144a.clear();
    }

    @Override // Fd.a
    public final void d(Set set) {
        HashSet hashSet = this.f5144a;
        hashSet.clear();
        HashSet hashSet2 = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashSet2.size() >= 50) {
                break;
            }
            S s6 = b.f5137a;
            if (str != null && str.length() != 0) {
                int codePointAt = str.codePointAt(0);
                if (!Character.isLetter(codePointAt)) {
                    if (codePointAt == 95) {
                        codePointAt = 95;
                    }
                }
                int length = str.length();
                int charCount = Character.charCount(codePointAt);
                while (true) {
                    if (charCount < length) {
                        int codePointAt2 = str.codePointAt(charCount);
                        if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                            charCount += Character.charCount(codePointAt2);
                        }
                    } else if (str.length() != 0) {
                        int codePointAt3 = str.codePointAt(0);
                        if (Character.isLetter(codePointAt3)) {
                            int length2 = str.length();
                            int charCount2 = Character.charCount(codePointAt3);
                            while (true) {
                                if (charCount2 >= length2) {
                                    String f6 = AbstractC4418u0.f(str, AbstractC4418u0.f52846a, AbstractC4418u0.f52851f);
                                    if (f6 != null) {
                                        str = f6;
                                    }
                                    Preconditions.checkNotNull(str);
                                    hashSet2.add(str);
                                } else {
                                    int codePointAt4 = str.codePointAt(charCount2);
                                    if (codePointAt4 == 95 || Character.isLetterOrDigit(codePointAt4)) {
                                        charCount2 += Character.charCount(codePointAt4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        hashSet.addAll(hashSet2);
    }
}
