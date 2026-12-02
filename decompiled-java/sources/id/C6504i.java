package id;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: renamed from: id.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6504i implements InterfaceC6498c {

    /* JADX INFO: renamed from: a */
    public final float f25194a;

    public C6504i(float f10) {
        this.f25194a = f10;
    }

    /* JADX INFO: renamed from: b */
    public static float m27736b(@NonNull RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // id.InterfaceC6498c
    /* JADX INFO: renamed from: a */
    public float mo27658a(@NonNull RectF rectF) {
        return this.f25194a * m27736b(rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6504i) && this.f25194a == ((C6504i) obj).f25194a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f25194a)});
    }
}
