package com.klu.ucdc.strategy;


import com.klu.ucdc.converter.Convertible;
import com.klu.ucdc.converter.CurrencyConverter;
import com.klu.ucdc.converter.LengthConverter;
import com.klu.ucdc.converter.MassConverter;
import com.klu.ucdc.converter.VolumeConverter;

public class ConverterFactory {
	public static Convertible getConverter(String type) {

        if (type.equalsIgnoreCase("length"))
            return new LengthConverter();

        if (type.equalsIgnoreCase("mass"))
            return new MassConverter();

        if (type.equalsIgnoreCase("volume"))
            return new VolumeConverter();

        if (type.equalsIgnoreCase("currency"))
            return new CurrencyConverter();

        return null;
    }


}



