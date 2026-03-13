package br.com.Rone;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})// target posso usar os dois campos dos tipos Type e Field

public @interface PrimeiraTabela {

    String value();

    //Arrays de valores
    String[] lista();

    long numeroCasa();

    //posso declarar num lugar outro não
    double valores() default 10d;
}
