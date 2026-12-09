package com.dna.jopt.touroptimizer.java.examples;

/*-
 * #%L
 * JOpt TourOptimizer Examples
 * %%
 * Copyright (C) 2017 - 2020 DNA Evolutions GmbH
 * %%
 * This file is subject to the terms and conditions defined in file 'src/main/resources/LICENSE.txt',
 * which is part of this repository.
 *
 * If not, see <https://www.dna-evolutions.com/>.
 * #L%
 */
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import com.dna.jopt.framework.body.IOptimization;

public class ExampleLicenseHelper {

    public static final String PUBLIC_JSON_LICENSE = "{\r\n"
    	+ "  \"version\" : \"1.2\",\r\n"
    	+ "  \"identifier\" : \"PUBLIC-\",\r\n"
    	+ "  \"description\" : \"Key provided to for evaluation purpose from DNA evolutions GmbH.\",\r\n"
    	+ "  \"contact\" : \"www.dna-evolutions.com\",\r\n"
    	+ "  \"modules\" : [ {\r\n"
    	+ "    \"Module:\" : \"Elements\",\r\n"
    	+ "    \"max\" : 20\r\n"
    	+ "  }, {\r\n"
    	+ "    \"Module:\" : \"Date\",\r\n"
    	+ "    \"creation\" : \"2025-02-04\",\r\n"
    	+ "    \"due\" : \"2029-01-28\"\r\n"
    	+ "  } ],\r\n"
    	+ "  \"key\" : \"PUBLIC-e6dc49fcbda599f45638d39794fd4f99b062c2ae96864e37ef\"\r\n"
    	+ "}";

    // The signed public evaluation license (up to 20 elements, valid until 2028-12-31), a
    // resource on the class path. The JSON inputs for TourOptimizer 2.1.0 carry this license;
    // the local core runs of these examples use PUBLIC_JSON_LICENSE.
    private static final String PUBLIC_LICENSE_RESOURCE = "/jopt-public-evaluation-2028.json";

    private static final String LICENSE_PATH = "src/main/resources/license/YOUR_LICENSE.jli";

    protected ExampleLicenseHelper() {
	// Nothing to do
    }

    public static boolean setLicense(IOptimization opti) throws IOException {

	return setLicense(opti, ExampleLicenseHelper.LICENSE_PATH);
    }

    public static boolean setLicense(IOptimization opti, String path) throws IOException {

	File myLicFile = new File(path);

	// Checks whether license file exists, otherwise uses the public evaluation
	// license (20 elements)
	if (myLicFile.exists()) {
	    opti.setLicenseJSON(myLicFile);
	}else {
	    // Try with public license
	    opti.setLicenseJSON(PUBLIC_JSON_LICENSE);
	}

	return true;
    }

    /**
     * Reads the signed public evaluation license from the class path.
     *
     * @return the license as JSON
     * @throws IOException if the license cannot be read
     */
    public static String publicLicenseJSON() throws IOException {

	try (InputStream in = ExampleLicenseHelper.class.getResourceAsStream(PUBLIC_LICENSE_RESOURCE)) {
	    if (in == null) {
		throw new IOException("Public evaluation license not found on the class path: "
			+ PUBLIC_LICENSE_RESOURCE);
	    }
	    return new String(in.readAllBytes(), StandardCharsets.UTF_8);
	}
    }
}
