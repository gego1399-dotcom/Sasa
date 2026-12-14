package org.chromium.net.httpflags;

import A.B;
import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.C2659i;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.chromium.net.httpflags.BaseFeatureOverrides;
import org.chromium.net.httpflags.ResolvedFlags;

/* loaded from: classes4.dex */
public final class BaseFeature {
    public static final String FLAG_PREFIX = "ChromiumBaseFeature_";
    public static final String PARAM_DELIMITER = "_PARAM_";

    /* renamed from: org.chromium.net.httpflags.BaseFeature$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type;

        static {
            int[] iArr = new int[ResolvedFlags.Value.Type.values().length];
            $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type = iArr;
            try {
                iArr[ResolvedFlags.Value.Type.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[ResolvedFlags.Value.Type.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[ResolvedFlags.Value.Type.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[ResolvedFlags.Value.Type.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[ResolvedFlags.Value.Type.BYTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class ParsedFlagName {
        public String featureName;
        public String paramName;

        public /* synthetic */ ParsedFlagName(int i10) {
            this();
        }

        private ParsedFlagName() {
        }
    }

    private BaseFeature() {
    }

    private static void applyOverride(String str, ResolvedFlags.Value value, Map<String, BaseFeatureOverrides.FeatureState.Builder> map) {
        ParsedFlagName parseFlagName = parseFlagName(str);
        if (parseFlagName == null) {
            return;
        }
        BaseFeatureOverrides.FeatureState.Builder builder = map.get(parseFlagName.featureName);
        if (builder == null) {
            builder = BaseFeatureOverrides.FeatureState.newBuilder();
            map.put(parseFlagName.featureName, builder);
        }
        String str2 = parseFlagName.paramName;
        if (str2 == null) {
            applyStateOverride(value, builder);
        } else {
            applyParamOverride(str2, value, builder);
        }
    }

    private static void applyParamOverride(String str, ResolvedFlags.Value value, BaseFeatureOverrides.FeatureState.Builder builder) {
        C2659i c2659i;
        AbstractC2663k abstractC2663k;
        ResolvedFlags.Value.Type type = value.getType();
        int i10 = AnonymousClass1.$SwitchMap$org$chromium$net$httpflags$ResolvedFlags$Value$Type[type.ordinal()];
        if (i10 == 1) {
            String str2 = value.getBoolValue() ? "true" : "false";
            Charset charset = StandardCharsets.UTF_8;
            C2659i c2659i2 = AbstractC2663k.f33463b;
            c2659i = new C2659i(str2.getBytes(charset));
        } else if (i10 == 2) {
            String l10 = Long.toString(value.getIntValue(), 10);
            Charset charset2 = StandardCharsets.UTF_8;
            C2659i c2659i3 = AbstractC2663k.f33463b;
            c2659i = new C2659i(l10.getBytes(charset2));
        } else if (i10 == 3) {
            String f6 = Float.toString(value.getFloatValue());
            Charset charset3 = StandardCharsets.UTF_8;
            C2659i c2659i4 = AbstractC2663k.f33463b;
            c2659i = new C2659i(f6.getBytes(charset3));
        } else {
            if (i10 != 4) {
                if (i10 != 5) {
                    throw new UnsupportedOperationException(B.B("Unsupported HTTP flag value type for base::Feature param `", str, "`: ", String.valueOf(type)));
                }
                abstractC2663k = value.getBytesValue();
                builder.putParams(str, abstractC2663k);
            }
            String stringValue = value.getStringValue();
            Charset charset4 = StandardCharsets.UTF_8;
            C2659i c2659i5 = AbstractC2663k.f33463b;
            c2659i = new C2659i(stringValue.getBytes(charset4));
        }
        abstractC2663k = c2659i;
        builder.putParams(str, abstractC2663k);
    }

    private static void applyStateOverride(ResolvedFlags.Value value, BaseFeatureOverrides.FeatureState.Builder builder) {
        ResolvedFlags.Value.Type type = value.getType();
        if (type != ResolvedFlags.Value.Type.BOOL) {
            throw new IllegalArgumentException(B.m("HTTP flag has type ", String.valueOf(type), ", but only boolean flags are supported as base::Feature overrides"));
        }
        builder.setEnabled(value.getBoolValue());
    }

    public static BaseFeatureOverrides getOverrides(ResolvedFlags resolvedFlags) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ResolvedFlags.Value> entry : resolvedFlags.flags().entrySet()) {
            try {
                applyOverride(entry.getKey(), entry.getValue(), hashMap);
            } catch (RuntimeException e10) {
                throw new IllegalArgumentException(B.m("Could not parse HTTP flag `", entry.getKey(), "` as a base::Feature override"), e10);
            }
        }
        BaseFeatureOverrides.Builder newBuilder = BaseFeatureOverrides.newBuilder();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            newBuilder.putFeatureStates((String) entry2.getKey(), (BaseFeatureOverrides.FeatureState) ((BaseFeatureOverrides.FeatureState.Builder) entry2.getValue()).m22build());
        }
        return (BaseFeatureOverrides) newBuilder.m22build();
    }

    private static ParsedFlagName parseFlagName(String str) {
        if (!str.startsWith(FLAG_PREFIX)) {
            return null;
        }
        String substring = str.substring(20);
        ParsedFlagName parsedFlagName = new ParsedFlagName(0);
        int indexOf = substring.indexOf(PARAM_DELIMITER);
        if (indexOf < 0) {
            parsedFlagName.featureName = substring;
            return parsedFlagName;
        }
        parsedFlagName.featureName = substring.substring(0, indexOf);
        parsedFlagName.paramName = substring.substring(indexOf + 7);
        return parsedFlagName;
    }
}
