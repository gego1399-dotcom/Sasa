package com.adjust.sdk;

import android.content.Context;
import android.net.Uri;
import com.adjust.sdk.meta.MetaInstallReferrerDetails;
import com.adjust.sdk.meta.MetaInstallReferrerResult;
import com.adjust.sdk.meta.MetaReferrerClient;
import com.adjust.sdk.meta.OnMetaInstallReferrerReadListener;
import com.adjust.sdk.scheduler.AsyncTaskExecutor;

/* loaded from: classes3.dex */
public final class H extends AsyncTaskExecutor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24148a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f24149b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24150c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24151d;

    public H(AdjustInstance adjustInstance, Context context, OnLastDeeplinkReadListener onLastDeeplinkReadListener) {
        this.f24151d = adjustInstance;
        this.f24149b = context;
        this.f24150c = onLastDeeplinkReadListener;
    }

    @Override // com.adjust.sdk.scheduler.AsyncTaskExecutor
    public final Object doInBackground(Object[] objArr) {
        String cachedDeeplink;
        switch (this.f24148a) {
            case 0:
                cachedDeeplink = ((AdjustInstance) this.f24151d).getCachedDeeplink(this.f24149b);
                try {
                    return Uri.parse(cachedDeeplink);
                } catch (Exception unused) {
                    return null;
                }
            default:
                try {
                    return MetaReferrerClient.getMetaInstallReferrer(this.f24149b, (String) this.f24150c, AdjustFactory.getLogger(), false);
                } catch (Exception e10) {
                    return new MetaInstallReferrerResult(e10.getMessage());
                }
        }
    }

    @Override // com.adjust.sdk.scheduler.AsyncTaskExecutor
    public final void onPostExecute(Object obj) {
        switch (this.f24148a) {
            case 0:
                ((OnLastDeeplinkReadListener) this.f24150c).onLastDeeplinkRead((Uri) obj);
                break;
            default:
                MetaInstallReferrerResult metaInstallReferrerResult = (MetaInstallReferrerResult) obj;
                OnMetaInstallReferrerReadListener onMetaInstallReferrerReadListener = (OnMetaInstallReferrerReadListener) this.f24151d;
                if (metaInstallReferrerResult == null) {
                    onMetaInstallReferrerReadListener.onFail("Meta Install Referrer result null");
                    break;
                } else {
                    MetaInstallReferrerDetails metaInstallReferrerDetails = metaInstallReferrerResult.metaInstallReferrerDetails;
                    if (metaInstallReferrerDetails == null) {
                        String str = metaInstallReferrerResult.error;
                        if (str == null) {
                            onMetaInstallReferrerReadListener.onFail("Meta Install Referrer details null");
                            break;
                        } else {
                            onMetaInstallReferrerReadListener.onFail(str);
                            break;
                        }
                    } else {
                        onMetaInstallReferrerReadListener.onInstallReferrerDetailsRead(metaInstallReferrerDetails);
                        break;
                    }
                }
        }
    }

    public H(Context context, String str, OnMetaInstallReferrerReadListener onMetaInstallReferrerReadListener) {
        this.f24149b = context;
        this.f24150c = str;
        this.f24151d = onMetaInstallReferrerReadListener;
    }
}
