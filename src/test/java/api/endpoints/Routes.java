package api.endpoints;

/*
 * Route class is only for URLS
 * GET - https://reqres.in/api/users?page=2
 * POST - https://reqres.in/api/users
 * PUT - https://reqres.in/api/users/538
 * DELETE - https://reqres.in/api/users/955
 * 
 * SO baseuRL - https://reqres.in/api
 */


public class Routes {

	public static String baseUrl = "https://reqres.in/api";
	
	public static String post_url = baseUrl+"/users";
	public static String get_url = baseUrl+"/users?page=2";
	public static String put_url = baseUrl+"/users/{userid}";
	public static String delete_url = baseUrl+"/users/{userid}";
	
}
