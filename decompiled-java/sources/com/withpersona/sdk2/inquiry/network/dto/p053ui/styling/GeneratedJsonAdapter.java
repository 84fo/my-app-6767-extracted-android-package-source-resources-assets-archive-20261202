package com.withpersona.sdk2.inquiry.network.dto.p053ui.styling;

import com.github.luben.zstd.BuildConfig;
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

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.dto.ui.styling.StepStyles_StepBackgroundColorStyleJsonAdapter, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles_StepBackgroundColorStyleJsonAdapter;", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$StepBackgroundColorStyle;", "Lhn/w;", "moshi", "<init>", "(Lhn/w;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lhn/m;", "reader", "fromJson", "(Lhn/m;)Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$StepBackgroundColorStyle;", "Lhn/t;", "writer", "value_", BuildConfig.FLAVOR, "toJson", "(Lhn/t;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$StepBackgroundColorStyle;)V", "Lhn/m$b;", "options", "Lhn/m$b;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$SimpleElementColor;", "nullableSimpleElementColorAdapter", "Lhn/h;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$ComplexElementColor;", "nullableComplexElementColorAdapter", "Ljava/lang/reflect/Constructor;", "constructorRef", "Ljava/lang/reflect/Constructor;", "network-inquiry_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GeneratedJsonAdapter extends AbstractC6234h<StepStyles.StepBackgroundColorStyle> {

    @Nullable
    private volatile Constructor<StepStyles.StepBackgroundColorStyle> constructorRef;

    @NotNull
    private final AbstractC6234h<StyleElements.ComplexElementColor> nullableComplexElementColorAdapter;

    @NotNull
    private final AbstractC6234h<StyleElements.SimpleElementColor> nullableSimpleElementColorAdapter;

    @NotNull
    private final AbstractC6239m.b options;

    public GeneratedJsonAdapter(@NotNull C6249w moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        AbstractC6239m.b bVarM26977a = AbstractC6239m.b.m26977a("base", "modal", "option", "staticCaptureTips");
        Intrinsics.checkNotNullExpressionValue(bVarM26977a, "of(...)");
        this.options = bVarM26977a;
        AbstractC6234h<StyleElements.SimpleElementColor> abstractC6234hM27074f = moshi.m27074f(StyleElements.SimpleElementColor.class, C7223q0.m30231d(), "base");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f, "adapter(...)");
        this.nullableSimpleElementColorAdapter = abstractC6234hM27074f;
        AbstractC6234h<StyleElements.ComplexElementColor> abstractC6234hM27074f2 = moshi.m27074f(StyleElements.ComplexElementColor.class, C7223q0.m30231d(), "option");
        Intrinsics.checkNotNullExpressionValue(abstractC6234hM27074f2, "adapter(...)");
        this.nullableComplexElementColorAdapter = abstractC6234hM27074f2;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(57);
        sb2.append("GeneratedJsonAdapter(");
        sb2.append("StepStyles.StepBackgroundColorStyle");
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // hn.AbstractC6234h
    @NotNull
    public StepStyles.StepBackgroundColorStyle fromJson(@NotNull AbstractC6239m reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.mo26959b();
        StyleElements.SimpleElementColor simpleElementColorFromJson = null;
        StyleElements.SimpleElementColor simpleElementColorFromJson2 = null;
        StyleElements.ComplexElementColor complexElementColorFromJson = null;
        StyleElements.SimpleElementColor simpleElementColorFromJson3 = null;
        int i10 = -1;
        while (reader.mo26963f()) {
            int iMo26950I = reader.mo26950I(this.options);
            if (iMo26950I == -1) {
                reader.mo26954O();
                reader.mo26955Q();
            } else if (iMo26950I == 0) {
                simpleElementColorFromJson = this.nullableSimpleElementColorAdapter.fromJson(reader);
            } else if (iMo26950I == 1) {
                simpleElementColorFromJson2 = this.nullableSimpleElementColorAdapter.fromJson(reader);
                i10 = -3;
            } else if (iMo26950I == 2) {
                complexElementColorFromJson = this.nullableComplexElementColorAdapter.fromJson(reader);
            } else if (iMo26950I == 3) {
                simpleElementColorFromJson3 = this.nullableSimpleElementColorAdapter.fromJson(reader);
            }
        }
        reader.mo26961d();
        if (i10 == -3) {
            return new StepStyles.StepBackgroundColorStyle(simpleElementColorFromJson, simpleElementColorFromJson2, complexElementColorFromJson, simpleElementColorFromJson3);
        }
        Constructor<StepStyles.StepBackgroundColorStyle> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = StepStyles.StepBackgroundColorStyle.class.getDeclaredConstructor(StyleElements.SimpleElementColor.class, StyleElements.SimpleElementColor.class, StyleElements.ComplexElementColor.class, StyleElements.SimpleElementColor.class, Integer.TYPE, C6898c.f27170c);
            this.constructorRef = declaredConstructor;
            Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
        }
        StepStyles.StepBackgroundColorStyle stepBackgroundColorStyleNewInstance = declaredConstructor.newInstance(simpleElementColorFromJson, simpleElementColorFromJson2, complexElementColorFromJson, simpleElementColorFromJson3, Integer.valueOf(i10), null);
        Intrinsics.checkNotNullExpressionValue(stepBackgroundColorStyleNewInstance, "newInstance(...)");
        return stepBackgroundColorStyleNewInstance;
    }

    @Override // hn.AbstractC6234h
    public void toJson(@NotNull AbstractC6246t writer, @Nullable StepStyles.StepBackgroundColorStyle value_) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.mo27005c();
        writer.mo27014o("base");
        this.nullableSimpleElementColorAdapter.toJson(writer, value_.getBase());
        writer.mo27014o("modal");
        this.nullableSimpleElementColorAdapter.toJson(writer, value_.getModal());
        writer.mo27014o("option");
        this.nullableComplexElementColorAdapter.toJson(writer, value_.getOption());
        writer.mo27014o("staticCaptureTips");
        this.nullableSimpleElementColorAdapter.toJson(writer, value_.getStaticCaptureTips());
        writer.mo27011g();
    }
}
