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

    // The signed public evaluation license (up to 20 elements, valid until 2028-12-31), a
    // resource on the class path.
    private static final String PUBLIC_LICENSE_RESOURCE = "/jopt-public-evaluation-2028.json";

    private static final String LICENSE_PATH = "src/main/resources/license/YOUR_LICENSE.json";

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
	    opti.setLicenseJSON(publicLicenseJSON());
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
