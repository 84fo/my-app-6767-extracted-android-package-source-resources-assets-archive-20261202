package p467u2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import com.github.luben.zstd.BuildConfig;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u2.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "pairs", "Landroid/os/Bundle;", "a", "([Lkotlin/Pair;)Landroid/os/Bundle;", "core-ktx_release"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C11581d {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Bundle m44978a(@NotNull Pair<String, ? extends Object>... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair<String, ? extends Object> pair : pairArr) {
            String strM29998a = pair.m29998a();
            Object objM29999b = pair.m29999b();
            if (objM29999b == null) {
                bundle.putString(strM29998a, null);
            } else if (objM29999b instanceof Boolean) {
                bundle.putBoolean(strM29998a, ((Boolean) objM29999b).booleanValue());
            } else if (objM29999b instanceof Byte) {
                bundle.putByte(strM29998a, ((Number) objM29999b).byteValue());
            } else if (objM29999b instanceof Character) {
                bundle.putChar(strM29998a, ((Character) objM29999b).charValue());
            } else if (objM29999b instanceof Double) {
                bundle.putDouble(strM29998a, ((Number) objM29999b).doubleValue());
            } else if (objM29999b instanceof Float) {
                bundle.putFloat(strM29998a, ((Number) objM29999b).floatValue());
            } else if (objM29999b instanceof Integer) {
                bundle.putInt(strM29998a, ((Number) objM29999b).intValue());
            } else if (objM29999b instanceof Long) {
                bundle.putLong(strM29998a, ((Number) objM29999b).longValue());
            } else if (objM29999b instanceof Short) {
                bundle.putShort(strM29998a, ((Number) objM29999b).shortValue());
            } else if (objM29999b instanceof Bundle) {
                bundle.putBundle(strM29998a, (Bundle) objM29999b);
            } else if (objM29999b instanceof CharSequence) {
                bundle.putCharSequence(strM29998a, (CharSequence) objM29999b);
            } else if (objM29999b instanceof Parcelable) {
                bundle.putParcelable(strM29998a, (Parcelable) objM29999b);
            } else if (objM29999b instanceof boolean[]) {
                bundle.putBooleanArray(strM29998a, (boolean[]) objM29999b);
            } else if (objM29999b instanceof byte[]) {
                bundle.putByteArray(strM29998a, (byte[]) objM29999b);
            } else if (objM29999b instanceof char[]) {
                bundle.putCharArray(strM29998a, (char[]) objM29999b);
            } else if (objM29999b instanceof double[]) {
                bundle.putDoubleArray(strM29998a, (double[]) objM29999b);
            } else if (objM29999b instanceof float[]) {
                bundle.putFloatArray(strM29998a, (float[]) objM29999b);
            } else if (objM29999b instanceof int[]) {
                bundle.putIntArray(strM29998a, (int[]) objM29999b);
            } else if (objM29999b instanceof long[]) {
                bundle.putLongArray(strM29998a, (long[]) objM29999b);
            } else if (objM29999b instanceof short[]) {
                bundle.putShortArray(strM29998a, (short[]) objM29999b);
            } else if (objM29999b instanceof Object[]) {
                Class<?> componentType = objM29999b.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Intrinsics.m30302d(objM29999b, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(strM29998a, (Parcelable[]) objM29999b);
                } else if (String.class.isAssignableFrom(componentType)) {
                    Intrinsics.m30302d(objM29999b, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(strM29998a, (String[]) objM29999b);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    Intrinsics.m30302d(objM29999b, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(strM29998a, (CharSequence[]) objM29999b);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + strM29998a + '\"');
                    }
                    bundle.putSerializable(strM29998a, (Serializable) objM29999b);
                }
            } else if (objM29999b instanceof Serializable) {
                bundle.putSerializable(strM29998a, (Serializable) objM29999b);
            } else if (objM29999b instanceof IBinder) {
                bundle.putBinder(strM29998a, (IBinder) objM29999b);
            } else if (objM29999b instanceof Size) {
                C11579b.m44974a(bundle, strM29998a, (Size) objM29999b);
            } else {
                if (!(objM29999b instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objM29999b.getClass().getCanonicalName() + " for key \"" + strM29998a + '\"');
                }
                C11579b.m44975b(bundle, strM29998a, (SizeF) objM29999b);
            }
        }
        return bundle;
    }
}
