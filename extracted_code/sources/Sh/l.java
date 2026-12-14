package Sh;

import P4.y;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public final class l implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final l f15101a = new l();

    @Override // Sh.n
    public final Object decodeMessage(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            v.f15106b.getClass();
            JSONTokener jSONTokener = new JSONTokener(v.a(byteBuffer));
            Object nextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return nextValue;
        } catch (JSONException e10) {
            throw new IllegalArgumentException("Invalid JSON", e10);
        }
    }

    @Override // Sh.n
    public final ByteBuffer encodeMessage(Object obj) {
        if (obj == null) {
            return null;
        }
        Object L02 = y.L0(obj);
        if (L02 instanceof String) {
            v vVar = v.f15106b;
            String quote = JSONObject.quote((String) L02);
            vVar.getClass();
            return v.b(quote);
        }
        v vVar2 = v.f15106b;
        String obj2 = L02.toString();
        vVar2.getClass();
        return v.b(obj2);
    }
}
