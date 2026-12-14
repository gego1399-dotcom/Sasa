package org.chromium.net;

import org.chromium.net.ExperimentalOptionsTranslator;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements ExperimentalOptionsTranslator.JsonPatch {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53611b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f53610a = i10;
        this.f53611b = obj;
    }

    @Override // org.chromium.net.ExperimentalOptionsTranslator.JsonPatch
    public final void applyTo(JSONObject jSONObject) {
        switch (this.f53610a) {
            case 0:
                ExperimentalOptionsTranslator.quicOptionsToJson(jSONObject, (QuicOptions) this.f53611b);
                break;
            case 1:
                ExperimentalOptionsTranslator.connectionMigrationOptionsToJson(jSONObject, (ConnectionMigrationOptions) this.f53611b);
                break;
            default:
                ExperimentalOptionsTranslator.dnsOptionsToJson(jSONObject, (DnsOptions) this.f53611b);
                break;
        }
    }
}
