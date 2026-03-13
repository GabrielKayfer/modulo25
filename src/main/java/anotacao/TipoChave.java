package anotacao;

import java.lang.annotation.*;

/**
 * @author gabriel.lira
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TipoChave {

    String value();
}
