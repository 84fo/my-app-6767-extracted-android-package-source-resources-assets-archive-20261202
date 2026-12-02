package com.withpersona.sdk2.inquiry.network.dto.p053ui;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Button;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6249w;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.dto.ui.BasicButtonAttributesJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/BasicButtonAttributesJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/BasicButtonAttributes;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/network/dto/ui/BasicButtonAttributes;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/network/dto/ui/BasicButtonAttributes;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "stringAdapter", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/Button$ButtonType;", "nullableButtonTypeAdapter", "nullableStringAdapter", BuildConfig.FLAVOR, "nullableIntAdapter", "Lcom/withpersona/sdk2/inquiry/network/dto/JsonLogicBoolean;", "nullableJsonLogicBooleanAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GeneratedJsonAdapter extends AbstractC6234h<BasicButtonAttributes> {

    @Nullable
    private volatile Constructor<BasicButtonAttributes> constructorRef;

    @NotNull
    private final AbstractC6234h<Button.ButtonType> nullableButtonTypeAdapter;

    @NotNull
    private final AbstractC6234h<Integer> nullableIntAdapter;

    @NotNull
    private final AbstractC6234h<JsonLogicBoolean> nullableJsonLogicBooleanAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    @NotNull
    private final AbstractC6234h<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull C6249w moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a(Text.type, "buttonType", "autoSubmitCountdownText", "autoSubmitIntervalSeconds", "hidden", "disabled");
        Intrinsics.checkNotNullExpressionValue(bVarM26977a, "of(...)");
        this.options = bVarM26977a;
        AbstractC6234h<String> abstractC6234hM27074f = moshi.m27074f(String.class, C7223q0.m30231d(), Text.type);
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f, "adapter(...)");
        this.stringAdapter = abstractC6234hM27074f;
        AbstractC6234h<Button.ButtonType> abstractC6234hM27074f2 = moshi.m27074f(Button.ButtonType.class, C7223q0.m30231d(), "buttonType");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f2, "adapter(...)");
        this.nullableButtonTypeAdapter = abstractC6234hM27074f2;
        AbstractC6234h<String> abstractC6234hM27074f3 = moshi.m27074f(String.class, C7223q0.m30231d(), "autoSubmitCountdownText");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f3, "adapter(...)");
        this.nullableStringAdapter = abstractC6234hM27074f3;
        AbstractC6234h<Integer> abstractC6234hM27074f4 = moshi.m27074f(Integer.class, C7223q0.m30231d(), "autoSubmitIntervalSeconds");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f4, "adapter(...)");
        this.nullableIntAdapter = abstractC6234hM27074f4;
        AbstractC6234h<JsonLogicBoolean> abstractC6234hM27074f5 = moshi.m27074f(JsonLogicBoolean.class, C7223q0.m30231d(), "hidden");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f5, "adapter(...)");
        this.nullableJsonLogicBooleanAdapter = abstractC6234hM27074f5;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(43);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("BasicButtonAttributes");
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public BasicButtonAttributes fromJson(@NotNull AbstractC6239m reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.mo26959b();
        int i10 = -1;
        String strFromJson = null;
        Button.ButtonType buttonTypeFromJson = null;
        String strFromJson2 = null;
        Integer numFromJson = null;
        JsonLogicBoolean jsonLogicBooleanFromJson = null;
        JsonLogicBoolean jsonLogicBooleanFromJson2 = null;
        while (reader.mo26963f()) {
            switch (reader.mo26950I(this.options)) {
                case -1:
                    reader.mo26954O();
                    reader.mo26955Q();
                    break;
                case 0:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        throw C6898c.m28994x(Text.type, Text.type, reader);
                    }
                    break;
                    break;
                case 1:
                    buttonTypeFromJson = this.nullableButtonTypeAdapter.fromJson(reader);
                    break;
                case 2:
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    i10 &= -5;
                    break;
                case 3:
                    numFromJson = this.nullableIntAdapter.fromJson(reader);
                    i10 &= -9;
                    break;
                case 4:
                    jsonLogicBooleanFromJson = this.nullableJsonLogicBooleanAdapter.fromJson(reader);
                    i10 &= -17;
                    break;
                case 5:
                    jsonLogicBooleanFromJson2 = this.nullableJsonLogicBooleanAdapter.fromJson(reader);
                    i10 &= -33;
                    break;
            }
        }
        reader.mo26961d();
        if (i10 == -61) {
            JsonLogicBoolean jsonLogicBoolean = jsonLogicBooleanFromJson2;
            JsonLogicBoolean jsonLogicBoolean2 = jsonLogicBooleanFromJson;
            Integer num = numFromJson;
            String str = strFromJson2;
            Button.ButtonType buttonType = buttonTypeFromJson;
            String str2 = strFromJson;
            if (str2 != null) {
                return new BasicButtonAttributes(str2, buttonType, str, num, jsonLogicBoolean2, jsonLogicBoolean);
            }
            throw C6898c.m28985o(Text.type, Text.type, reader);
        }
        JsonLogicBoolean jsonLogicBoolean3 = jsonLogicBooleanFromJson2;
        JsonLogicBoolean jsonLogicBoolean4 = jsonLogicBooleanFromJson;
        Integer num2 = numFromJson;
        String str3 = strFromJson2;
        Button.ButtonType buttonType2 = buttonTypeFromJson;
        String str4 = strFromJson;
        Constructor<BasicButtonAttributes> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = BasicButtonAttributes.class.getDeclaredConstructor(String.class, Button.ButtonType.class, String.class, Integer.class, JsonLogicBoolean.class, JsonLogicBoolean.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        if (str4 == null) {
            throw C6898c.m28985o(Text.type, Text.type, reader);
        }
        BasicButtonAttributes basicButtonAttributesNewInstance = declaredConstructor.newInstance(str4, buttonType2, str3, num2, jsonLogicBoolean4, jsonLogicBoolean3, Integer.valueOf(i10), null);
        Intrinsics.checkNotNullExpressionValue(basicButtonAttributesNewInstance, "newInstance(...)");
        return basicButtonAttributesNewInstance;
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable BasicButtonAttributes value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o(Text.type);
        this.stringAdapter.toJson(writer, value_.getText());
        writer.mo27014o("buttonType");
        this.nullableButtonTypeAdapter.toJson(writer, value_.getButtonType());
        writer.mo27014o("autoSubmitCountdownText");
        this.nullableStringAdapter.toJson(writer, value_.getAutoSubmitCountdownText());
        writer.mo27014o("autoSubmitIntervalSeconds");
        this.nullableIntAdapter.toJson(writer, value_.getAutoSubmitIntervalSeconds());
        writer.mo27014o("hidden");
        this.nullableJsonLogicBooleanAdapter.toJson(writer, value_.getHidden());
        writer.mo27014o("disabled");
        this.nullableJsonLogicBooleanAdapter.toJson(writer, value_.getDisabled());
        writer.mo27011g();
    }
}
