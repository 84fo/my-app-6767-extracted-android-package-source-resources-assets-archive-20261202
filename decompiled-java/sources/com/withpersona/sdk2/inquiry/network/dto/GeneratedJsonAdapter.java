package com.withpersona.sdk2.inquiry.network.dto;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6227a0;
import hn.C6249w;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p225jn.C6898c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.dto.NextStep_Ui_ConfigJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\"\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001aR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/NextStep_Ui_ConfigJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Ui$Config;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Ui$Config;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Ui$Config;)V", "Lhn/m$b;", "options", "Lhn/m$b;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "nullableListOfUiComponentConfigAdapter", "Lhn/h;", BuildConfig.FLAVOR, "nullableBooleanAdapter", "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$Ui$Localizations;", "nullableLocalizationsAdapter", "Lcom/withpersona/sdk2/inquiry/network/core/dto/UiComponentError;", "nullableListOfUiComponentErrorAdapter", "nullableStringAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GeneratedJsonAdapter extends AbstractC6234h<NextStep.C3313Ui.Config> {

    @Nullable
    private volatile Constructor<NextStep.C3313Ui.Config> constructorRef;

    @NotNull
    private final AbstractC6234h<Boolean> nullableBooleanAdapter;

    @NotNull
    private final AbstractC6234h<List<UiComponentConfig>> nullableListOfUiComponentConfigAdapter;

    @NotNull
    private final AbstractC6234h<List<UiComponentError>> nullableListOfUiComponentErrorAdapter;

    @NotNull
    private final AbstractC6234h<NextStep.C3313Ui.Localizations> nullableLocalizationsAdapter;

    @NotNull
    private final AbstractC6234h<String> nullableStringAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    public GeneratedJsonAdapter(@NotNull C6249w moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("components", "backStepEnabled", "cancelButtonEnabled", "terminal", "localizations", "serverComponentErrors", "webviewUrl");
        Intrinsics.checkNotNullExpressionValue(bVarM26977a, "of(...)");
        this.options = bVarM26977a;
        AbstractC6234h<List<UiComponentConfig>> abstractC6234hM27074f = moshi.m27074f(C6227a0.m26931j(List.class, UiComponentConfig.class), C7223q0.m30231d(), "components");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f, "adapter(...)");
        this.nullableListOfUiComponentConfigAdapter = abstractC6234hM27074f;
        AbstractC6234h<Boolean> abstractC6234hM27074f2 = moshi.m27074f(Boolean.class, C7223q0.m30231d(), "backStepEnabled");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f2, "adapter(...)");
        this.nullableBooleanAdapter = abstractC6234hM27074f2;
        AbstractC6234h<NextStep.C3313Ui.Localizations> abstractC6234hM27074f3 = moshi.m27074f(NextStep.C3313Ui.Localizations.class, C7223q0.m30231d(), "localizations");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f3, "adapter(...)");
        this.nullableLocalizationsAdapter = abstractC6234hM27074f3;
        AbstractC6234h<List<UiComponentError>> abstractC6234hM27074f4 = moshi.m27074f(C6227a0.m26931j(List.class, UiComponentError.class), C7223q0.m30231d(), "serverComponentErrors");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f4, "adapter(...)");
        this.nullableListOfUiComponentErrorAdapter = abstractC6234hM27074f4;
        AbstractC6234h<String> abstractC6234hM27074f5 = moshi.m27074f(String.class, C7223q0.m30231d(), "webviewUrl");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f5, "adapter(...)");
        this.nullableStringAdapter = abstractC6234hM27074f5;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("NextStep.Ui.Config");
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public NextStep.C3313Ui.Config fromJson(@NotNull AbstractC6239m reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.mo26959b();
        int i10 = -1;
        List<UiComponentConfig> listFromJson = null;
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        Boolean boolFromJson3 = null;
        NextStep.C3313Ui.Localizations localizationsFromJson = null;
        List<UiComponentError> listFromJson2 = null;
        String strFromJson = null;
        while (reader.mo26963f()) {
            switch (reader.mo26950I(this.options)) {
                case -1:
                    reader.mo26954O();
                    reader.mo26955Q();
                    break;
                case 0:
                    listFromJson = this.nullableListOfUiComponentConfigAdapter.fromJson(reader);
                    break;
                case 1:
                    boolFromJson = this.nullableBooleanAdapter.fromJson(reader);
                    i10 &= -3;
                    break;
                case 2:
                    boolFromJson2 = this.nullableBooleanAdapter.fromJson(reader);
                    i10 &= -5;
                    break;
                case 3:
                    boolFromJson3 = this.nullableBooleanAdapter.fromJson(reader);
                    i10 &= -9;
                    break;
                case 4:
                    localizationsFromJson = this.nullableLocalizationsAdapter.fromJson(reader);
                    i10 &= -17;
                    break;
                case 5:
                    listFromJson2 = this.nullableListOfUiComponentErrorAdapter.fromJson(reader);
                    i10 &= -33;
                    break;
                case 6:
                    strFromJson = this.nullableStringAdapter.fromJson(reader);
                    i10 &= -65;
                    break;
            }
        }
        reader.mo26961d();
        if (i10 == -127) {
            String str = strFromJson;
            List<UiComponentError> list = listFromJson2;
            NextStep.C3313Ui.Localizations localizations = localizationsFromJson;
            Boolean bool = boolFromJson3;
            return new NextStep.C3313Ui.Config(listFromJson, boolFromJson, boolFromJson2, bool, localizations, list, str);
        }
        String str2 = strFromJson;
        List<UiComponentError> list2 = listFromJson2;
        NextStep.C3313Ui.Localizations localizations2 = localizationsFromJson;
        Boolean bool2 = boolFromJson3;
        Boolean bool3 = boolFromJson2;
        Boolean bool4 = boolFromJson;
        List<UiComponentConfig> list3 = listFromJson;
        Constructor<NextStep.C3313Ui.Config> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = NextStep.C3313Ui.Config.class.getDeclaredConstructor(List.class, Boolean.class, Boolean.class, Boolean.class, NextStep.C3313Ui.Localizations.class, List.class, String.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        NextStep.C3313Ui.Config configNewInstance = declaredConstructor.newInstance(list3, bool4, bool3, bool2, localizations2, list2, str2, Integer.valueOf(i10), null);
        Intrinsics.checkNotNullExpressionValue(configNewInstance, "newInstance(...)");
        return configNewInstance;
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable NextStep.C3313Ui.Config value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("components");
        this.nullableListOfUiComponentConfigAdapter.toJson(writer, value_.getComponents());
        writer.mo27014o("backStepEnabled");
        this.nullableBooleanAdapter.toJson(writer, value_.getBackStepEnabled());
        writer.mo27014o("cancelButtonEnabled");
        this.nullableBooleanAdapter.toJson(writer, value_.getCancelButtonEnabled());
        writer.mo27014o("terminal");
        this.nullableBooleanAdapter.toJson(writer, value_.getTerminal());
        writer.mo27014o("localizations");
        this.nullableLocalizationsAdapter.toJson(writer, value_.getLocalizations());
        writer.mo27014o("serverComponentErrors");
        this.nullableListOfUiComponentErrorAdapter.toJson(writer, value_.getServerComponentErrors());
        writer.mo27014o("webviewUrl");
        this.nullableStringAdapter.toJson(writer, value_.getWebviewUrl());
        writer.mo27011g();
    }
}
