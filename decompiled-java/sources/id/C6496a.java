package id;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: renamed from: id.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6496a implements InterfaceC6498c {

    /* JADX INFO: renamed from: a */
    public final float f25140a;

    public C6496a(float f10) {
        this.f25140a = f10;
    }

    @Override // id.InterfaceC6498c
    /* JADX INFO: renamed from: a */
    public float mo27658a(@NonNull RectF rectF) {
        return this.f25140a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6496a) && this.f25140a == ((C6496a) obj).f25140a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f25140a)});
    }
}
